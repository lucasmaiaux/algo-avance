package fr.campus.visitor;

import fr.campus.model.game.BoardGameBase;

public interface GameVisitor {
    void visitBoardGame(BoardGameBase game);
    //void visitCardGame(CardGame game);
}
