package io.github.logic;

public abstract class GameMode {
    protected final Board board;
    protected final Snake snake;
    protected boolean gameOver = false;

    public GameMode(int width, int height) {
        this.board = new Board(width, height);
        this.snake = new Snake(new Cell(width / 2, height / 2));
    }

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

    public void changeDirection(Direction d) { snake.setDirection(d); }

    public abstract void onItemEaten(Item item);
    public abstract void spawnItems();
    public abstract GameModeType getType();

    public boolean isGameOver() { return gameOver; }
    public int getScore() { return snake.getLength(); } //Returnere slangens længde som score
    public Snake getSnake() { return snake; }
    public Board getBoard() { return board; }
}