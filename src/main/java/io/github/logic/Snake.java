package io.github.logic;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;

public class Snake {
    private final ArrayDeque<Cell> body = new ArrayDeque<>();
    private Direction direction;        // retningen slangen sidst faktisk bevægede sig i
    private Direction queuedDirection;  // retningen spilleren har bedt om
    private Direction previousDirection; // retningen før sidste skridt (bruges til at dreje hovedet glat)
    private int pendingGrowth = 0;
    private Cell previousHead = null;   // hvor hovedet var før sidste skridt (bruges til glat animation)
    private Cell previousTail = null;   // feltet halen forlod i sidste skridt (null hvis slangen voksede)

    public static final int START_LENGTH = 2;

    public Snake(Cell start) { //Starter med hoved, krop og hale bag hovedet (slangen kører mod højre)
        for (int i = 0; i < START_LENGTH; i++) {
            body.addLast(new Cell(start.getX() - i, start.getY()));
        }
        direction = Direction.RIGHT;
        queuedDirection = Direction.RIGHT;
        previousDirection = Direction.RIGHT;
    }

    public void move() { //Sætter nyt hoved foran og fjerner halen. Skal slangen vokse, beholder den halen
        previousDirection = direction;
        direction = queuedDirection;
        previousHead = body.peekFirst();
        body.addFirst(nextHead());

        if (pendingGrowth > 0) {
            pendingGrowth--;
            previousTail = null;           // halen blev stående
        } else {
            previousTail = body.removeLast();
        }
    }

    public void grow() { //Noterer at slangen skal vokse
        pendingGrowth++;
    }

    public void shrink() { //Gør slangen kortere. Hvis slangen var apå vej til at vokse, annnuleres dette. Slangen kan ikke være mindre en 1
        if (pendingGrowth > 0) {
            pendingGrowth--;
        } else if (body.size() > 1) {
            body.removeLast();
        }
        previousTail = null; // halen skal ikke glide fra et gammelt felt
    }

    public boolean collidesWith(Cell next) { // Tjekker om hovedet rammer slangens krop. Vokser slangen IKKE, så må den gerne flyttes ind hvor slangens hale er
        if (!occupies(next)) return false;
        return willGrow() || !next.equals(getTail());
    }

    public Cell nextHead() { //Regner ud hvilken cell det næste hovede skal være i
        Cell head = body.peekFirst();
        return new Cell(head.getX() + queuedDirection.getDx(),
                head.getY() + queuedDirection.getDy());
    }

    public void setDirection(Direction newDirection) { //Skifter retning og tjekker for at den ikke kan vende 180 grader. Gør også at to hurtige tast ikke kan snyde
        if (newDirection != direction.opposite()) {
            queuedDirection = newDirection;
        }
    }

    // Giver retningen slangen sidst bevægede sig i
    public Direction getDirection() { return direction; }
    // Giver retningen før sidste skridt (bruges til at dreje hovedet glat)
    public Direction getPreviousDirection() { return previousDirection; }
    // Giver feltet hovedet var i før sidste skridt (bruges til glat animation)
    public Cell getPreviousHead() { return previousHead; }
    // Giver feltet halen forlod i sidste skridt (null hvis slangen voksede)
    public Cell getPreviousTail() { return previousTail; }
    // Giver feltet hovedet er i
    public Cell getHead() { return body.peekFirst(); }
    // Giver feltet halen er i
    public Cell getTail() { return body.peekLast(); }
    // Tjekker om slangen fylder det givne felt
    public boolean occupies(Cell p) { return body.contains(p); }
    // Fortæller om slangen skal vokse i de næste skridt
    public boolean willGrow() { return pendingGrowth > 0; }
    // Giver alle slangens felter, fra hoved til hale. Listen kan ikke ændres udefra
    public Collection<Cell> getBody() { return Collections.unmodifiableCollection(body); }
    // Giver hvor mange felter slangen fylder
    public int getLength() { return body.size(); }
}