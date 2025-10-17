package fr.campus.model.player;

import fr.campus.model.board.CellState;

import java.io.Serializable;

public class Player implements Serializable {
    private CellState representation;

    public Player(CellState representation) {
        this.representation = representation;
    }

    public CellState getRepresentation() {
        return representation;
    }

    public int getNumber() {
        return representation.getNumber();
    }
}
