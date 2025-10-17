package fr.campus.visitor;

import fr.campus.model.game.BoardGameBase;
import fr.campus.view.GameView;

public class DisplayVisitor implements GameVisitor {
    private GameView view;

    public DisplayVisitor(GameView view) {
        this.view = view;
    }

    @Override
    public void visitBoardGame(BoardGameBase game) {
        view.displayBoard(game.getBoard());
    }

//    @Override
//    public void visitCardGame(CardGame game) {
//        view.displayCards(game.getHand());
//    }
}
