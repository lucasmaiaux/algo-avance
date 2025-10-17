package fr.campus.model.game.tictactoe;

import fr.campus.model.board.CellState;
import fr.campus.model.board.Position;
import fr.campus.model.game.BoardGameBase;
import fr.campus.model.player.Player;


import java.util.ArrayList;
import java.util.List;

public class TicTacToe extends BoardGameBase {

    public TicTacToe() {
        this.board = new TicTacToeBoard(3, 3);
        this.currentPlayerTurn = 1;
    }

    @Override
    public void initGame(int gameMode) {
        switch (gameMode) {
            case 1 -> {
                player1 = new Player(CellState.PLAYER_1);
                player2 = new Player(CellState.PLAYER_2);
            }
            case 2 -> {
                player1 = new Player(CellState.PLAYER_1);
                player2 = new TicTacToeAI(CellState.PLAYER_2, this);
            }
            case 3 -> {
                player1 = new TicTacToeAI(CellState.PLAYER_1, this);
                player2 = new TicTacToeAI(CellState.PLAYER_2, this);
            }
        }
    }

    @Override
    public List<Position> getAvailableMoves() {
        List<Position> moves = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Position pos = new Position(i, j);
                if (board.getCell(pos).isEmpty()) {
                    moves.add(pos);
                }
            }
        }
        return moves;
    }

    public boolean checkLine(int row, Player player) {
        for (int i = 0; i < board.getWidth(); i++) {
            Position pos = new Position(i, row);
            if (!board.getCell(pos).isOwnedBy(player)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkCol(int col, Player player) {
        for (int i = 0; i < board.getHeight(); i++) {
            Position pos = new Position(col, i);
            if (!board.getCell(pos).isOwnedBy(player)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkLeftDiag(Player player) {
        int min_size = Math.min(board.getWidth(), board.getHeight());
        for (int i = 0; i < min_size; i++) {
            Position pos = new Position(i, i);
            if (!board.getCell(pos).isOwnedBy(player)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkRightDiag(Player player) {
        int min_size = Math.min(board.getWidth(), board.getHeight());
        for (int i = 0; i < min_size; i++) {
            Position pos = new Position(board.getWidth() - 1 - i, i);
            if (!board.getCell(pos).isOwnedBy(player)) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected boolean checkWin(Player player) {
        for (int i = 0; i < board.getWidth(); i++) {
            if (checkLine(i, player) || checkCol(i, player)) {
                return true;
            }
        }
        return checkLeftDiag(player) || checkRightDiag(player);
    }

    @Override
    public boolean isGameOver() {
        return checkWin(player1) || checkWin(player2) || getAvailableMoves().isEmpty();
    }

    @Override
    public Player getWinner() {
        if (checkWin(player1)) return player1;
        if (checkWin(player2)) return player2;
        return null;
    }

    private void customDelay(int delay) {
        try {
            Thread.sleep(delay);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public Position computerMove;

    public int minimax (int depth, int turn) {
        if (checkWin(player1)) return +1;
        if (checkWin(player2)) return -1;

        List<Position> positionsAvailable = getAvailableMoves();
        if (depth == 0) {
            //System.out.println("Minimax: turn = " + turn + ", available positions = " + positionsAvailable.size());
        }
        if (positionsAvailable.isEmpty()) return 0;

        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        Position bestMove = null;

        for (int i = 0; i < positionsAvailable.size(); i++) {
            Position position = positionsAvailable.get(i);
            if (turn == 1) {
                board.setCell(position, player1);
                int currentScore = minimax(depth + 1, 2);
                board.getCell(position).clear();

                if (depth == 0) {
                    //System.out.println("Score for position (" + position.toString() + " = " + currentScore);
                }

                if (currentScore > max) {
                    max = currentScore;
                    if (depth == 0) {
                        bestMove = position;
                    }
                }

                if (max == 1) {
                    break;
                }
            }
            else if (turn == 2) {
                board.setCell(position, player2);
                int currentScore = minimax(depth + 1, 1);
                board.getCell(position).clear();

                if (depth == 0) {
                    //System.out.println("Score for position " + position.toString() + " = " + currentScore);
                }

                if (currentScore < min) {
                    min = currentScore;
                    if (depth == 0) {
                        bestMove = position;
                    }
                }

                if (min == -1) {
                    break;
                }
            }
        }

        if (depth == 0) {
            if (bestMove != null) {
                computerMove = bestMove;
            } else {
                if (!positionsAvailable.isEmpty()) {
                    computerMove = positionsAvailable.get(0);
                }
            }
            //System.out.println("Minimax final: bestMove=" + bestMove + ", computerMove=" + computerMove);
        }

        return turn == 1 ? max : min;
    }
}
