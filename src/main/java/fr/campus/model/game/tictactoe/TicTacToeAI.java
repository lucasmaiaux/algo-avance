package fr.campus.model.game.tictactoe;

import fr.campus.model.board.CellState;
import fr.campus.model.board.Position;
import fr.campus.model.game.Board;
import fr.campus.model.player.PlayerAI;

public class TicTacToeAI extends PlayerAI {
    private TicTacToe game;

    public TicTacToeAI(CellState representation, TicTacToe game) {
        super(representation);
        this.game = game;
    }

    @Override
    public Position generateMove(Board board) {
        int turn = (this.getRepresentation() == game.getPlayer1().getRepresentation()) ? 1 : 2;
        //System.out.println("TicTacToeAI: My representation = " + this.getRepresentation());
        //System.out.println("TicTacToeAI: Player1 representation = " + game.getPlayer1().getRepresentation());
        //System.out.println("TicTacToeAI: Turn = " + turn);
        game.minimax(0, turn);
        //System.out.println("TicTacToeAI: computerMove = " + game.computerMove);
        return game.computerMove;
    }
}
