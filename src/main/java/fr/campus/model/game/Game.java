package fr.campus.model.game;

import fr.campus.model.move.Move;
import fr.campus.model.player.Player;
import fr.campus.visitor.GameVisitor;

public interface Game {
    void initGame(int gameMode);
    boolean isGameOver();
    Player getWinner();
    Player getCurrentPlayer();
    void applyMove(Move move);
    void accept(GameVisitor visitor);
}
