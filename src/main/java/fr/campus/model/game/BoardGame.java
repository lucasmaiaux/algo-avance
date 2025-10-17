package fr.campus.model.game;

import fr.campus.model.board.Position;
import java.util.List;

public interface BoardGame extends Game {
    Board getBoard();
    boolean isValidMove(Position position);
    List<Position> getAvailableMoves();
}
