package io.github.logic;

import io.github.model.Question;

import java.util.List;

public abstract class GameMode {
    protected final Board board;
    protected final Snake snake;
    protected boolean gameOver = false;

    // Laver brættet og placerer slangen midt på det
    public GameMode(int width, int height) {
        this.board = new Board(width, height);
        this.snake = new Snake(new Cell(width / 2, height / 2));
    }

    // Ét skridt i spillet: flytter slangen, tjekker for game over og om slangen spiser noget
    public void tick() {
        if (gameOver) return; //Sker ingenting hvis gameover

        Cell next = snake.nextHead(); //Regner ud hvor hovedet skal hen

        if (!board.isInside(next) || snake.collidesWith(next)) { //Hvis det er uden for brættet eller slangen rammer sig selv = gameover
            gameOver = true;
            return;
        }

        Item item = board.itemAt(next); //Slangen flytter så
        snake.move();

        if (item != null) {
            board.removeItem(item);
            onItemEaten(item);
        }
    }

    // Sender spillerens tastetryk videre til slangen
    public void changeDirection(Direction d) { snake.setDirection(d); }

    // Kaldes når slangen spiser en ting. (Afhængig af gamemode)
    public abstract void onItemEaten(Item item);

    // Lægger nye ting ud på brættet. (Afhægnig af gamemode)
    public abstract void spawnItems();

    // Fortæller hvilken gamemode det er (fx QUIZ)
    public abstract GameModeType getType();

    public abstract void setQuestions(List<Question> questions);

    public abstract boolean isQuestionsEmpty();

    public boolean isGameOver() { return gameOver; }

    public int getScore() { return snake.getLength() - 2; } //Returnere slangens længde som score

    public Snake getSnake() { return snake; }

    public Board getBoard() { return board; }
}