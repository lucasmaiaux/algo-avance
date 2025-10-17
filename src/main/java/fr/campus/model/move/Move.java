package fr.campus.model.move;

import fr.campus.model.game.Game;

public interface Move {
    boolean isValid(Game game);
}
