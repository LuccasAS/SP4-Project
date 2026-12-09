package io.github.logic;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;

public class Snake {
    private final ArrayDeque<Cell> body = new ArrayDeque<>();
    private Direction direction;        // retningen slangen sidst faktisk bevægede sig i
    private Direction queuedDirection;  // retningen spilleren har bedt om
    private int pendingGrowth = 0;

    public Snake(Cell start) {
        body.addFirst(start);
        direction = Direction.RIGHT;
        queuedDirection = Direction.RIGHT;
    }

    public void move() { //Sætter nyt hoved foran og fjerner halen. Skal slangen vokse, beholder den halen
        direction = queuedDirection;
        body.addFirst(nextHead());

        if (pendingGrowth > 0) {
            pendingGrowth--;
        } else {
            body.removeLast();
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

    public Cell getHead() { return body.peekFirst(); }
    public Cell getTail() { return body.peekLast(); }
    public boolean occupies(Cell p) { return body.contains(p); }
    public boolean willGrow() { return pendingGrowth > 0; }
    public Collection<Cell> getBody() { return Collections.unmodifiableCollection(body); }
    public int getLength() { return body.size(); }
}