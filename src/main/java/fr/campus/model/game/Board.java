package fr.campus.model.game;

import fr.campus.model.board.Cell;
import fr.campus.model.board.Position;
import fr.campus.model.player.Player;

import java.io.Serializable;

public abstract class Board implements Serializable {
    protected final int width;
    protected final int height;
    protected Cell[][] cells;

    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];
        initializeCells();
    }

    protected void initializeCells() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                cells[j][i] = new Cell();
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Cell getCell(Position pos) {
        if (!pos.isValid(width, height)) {
            throw new IllegalArgumentException("Position invalide");
        }
        return cells[pos.getX()][pos.getY()];
    }

    public void setCell(Position pos, Player player) {
        getCell(pos).setOwner(player);
    }
}