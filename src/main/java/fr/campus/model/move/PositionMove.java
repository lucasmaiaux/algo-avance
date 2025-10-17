package fr.campus.model.move;

import fr.campus.model.board.Position;
import fr.campus.model.game.BoardGame;
import fr.campus.model.game.Game;

public class PositionMove implements Move {
    private Position position;

    public PositionMove(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    @Override
    public boolean isValid(Game game) {
        if (game instanceof BoardGame boardGame) {
            return boardGame.isValidMove(position);
        }
        return false;
    }
}

