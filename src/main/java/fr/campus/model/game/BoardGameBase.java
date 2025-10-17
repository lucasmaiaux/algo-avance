package fr.campus.model.game;

import fr.campus.model.board.Position;
import fr.campus.model.move.Move;
import fr.campus.model.move.PositionMove;
import fr.campus.model.player.Player;
import fr.campus.visitor.GameVisitor;

import java.io.Serializable;
import java.util.List;

public abstract class BoardGameBase implements BoardGame, Serializable {
    protected Board board;
    protected Player player1;
    protected Player player2;
    protected int currentPlayerTurn;

    @Override
    public Player getCurrentPlayer() {
        return (currentPlayerTurn == 1) ? player1 : player2;
    }

    public void switchTurn() {
        currentPlayerTurn = (currentPlayerTurn == 1) ? 2 : 1;
    }

    @Override
    public boolean isValidMove(Position position) {
        return position.isValid(board.getWidth(), board.getHeight())
                && board.getCell(position).isEmpty()
                && !isGameOver();
    }

    @Override
    public void applyMove(Move move) {
        if (!(move instanceof PositionMove posMove)) {
            throw new IllegalArgumentException("Type de coup invalide");
        }

        Position position = posMove.getPosition();

        if (!isValidMove(position)) {
            throw new IllegalArgumentException("Position invalide");
        }

        Player currentPlayer = getCurrentPlayer();
        board.setCell(position, currentPlayer);

        if (!isGameOver()) {
            switchTurn();
        }
    }

    @Override
    public Board getBoard() {
        return board;
    }

    @Override
    public void accept(GameVisitor visitor) {
        visitor.visitBoardGame(this);
    }

    protected abstract boolean checkWin(Player player);
    public abstract List<Position> getAvailableMoves();
}
