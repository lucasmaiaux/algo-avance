package fr.campus.model.board;

import java.io.Serializable;

public class Position implements Serializable {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public boolean isValid(int maxX, int maxY) {
        return (x >= 0 && x < maxX && y >= 0 && y < maxY);
    }

    public boolean isOnSameRow(Position other) {
        return this.y == other.y;
    }

    public boolean isOnSameColumn(Position other) {
        return this.x == other.x;
    }

    public boolean isOnSameDiagonal(Position other) {
        return Math.abs(this.x - other.x) == Math.abs(this.y - other.y);
    }

}