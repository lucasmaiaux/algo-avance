package fr.campus.model.player;

import fr.campus.model.board.CellState;
import fr.campus.model.board.Position;
import fr.campus.model.game.Board;
import fr.campus.model.game.puissance4.Puissance4;

import java.io.Serializable;

public class PlayerAI extends Player implements Serializable {
    public PlayerAI(CellState representation) {
        super(representation);
    }

    public Position generateMove(Board board) {
        Position pos;
        do {
            int random_row = (int) ((Math.random() * board.getHeight()));
            int random_col = (int) ((Math.random() * board.getWidth()));
            pos = new Position(random_col, random_row);
        } while (!board.getCell(pos).isEmpty());

        return pos;
    }

    public int generateMoveCol(Puissance4 puissance4, Board board) {
        int random_col;
        do {
            random_col = (int) ((Math.random() * board.getWidth()));

        } while (puissance4.checkColFull(random_col));

        return random_col;
    }
}
