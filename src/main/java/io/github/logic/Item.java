package io.github.logic;

public abstract class Item {
    private final Cell cell;

    public Item(Cell cell) {
        this.cell = cell;
    }

    public Cell getCell() { return cell; }
}
