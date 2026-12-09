package io.github.logic;

import java.util.ArrayList;
import java.util.Random;

public class Board {
    private final int width;
    private final int height;
    private final ArrayList<Item> items = new ArrayList<>();
    private final Random random = new Random();

    public Board(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addItem(Item item) { items.add(item); }

    public void removeItem(Item item) { items.remove(item); }

    public ArrayList<Item> getItems() { return items; }

    public boolean isInside(Cell cell) { //Bruges til at se om slangen er inde for grid
        return cell.getX() >= 0 && cell.getX() < width
                && cell.getY() >= 0 && cell.getY() < height;
    }

    public Item itemAt(Cell cell) { //Tjekker om der ligger noget på bestemt felt
        for (Item item : items) {
            if (item.getCell().equals(cell)) {
                return item;
            }
        }
        return null;
    }

    public Cell randomFreeCell(Snake snake) { //Finder et tilfældigt cell, hvor hverken slangen eller en frugt er. Er dette ikke muligt returnere den null
        ArrayList<Cell> free = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Cell cell = new Cell(x, y);
                if (!snake.occupies(cell) && itemAt(cell) == null) {
                    free.add(cell);
                }
            }
        }
        if (free.isEmpty()) return null;
        return free.get(random.nextInt(free.size()));
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}