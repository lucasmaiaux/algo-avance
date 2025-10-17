package fr.campus.model.game.puissance4;

import fr.campus.model.board.CellState;
import fr.campus.model.board.Position;
import fr.campus.model.game.BoardGameBase;
import fr.campus.model.player.PlayerAI;
import fr.campus.model.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;

public class Puissance4 extends BoardGameBase {

    public Puissance4() {
        this.board = new Puissance4Board(7, 6);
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
                player2 = new PlayerAI(CellState.PLAYER_2);
            }
            case 3 -> {
                player1 = new PlayerAI(CellState.PLAYER_1);
                player2 = new PlayerAI(CellState.PLAYER_2);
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

    public boolean checkColFull(int col) {
        boolean isFull = true;
        for (int i = 0; i < board.getHeight(); i++) {
            Position position = new Position(col, i);
            if (board.getCell(position).isEmpty()) {
                isFull = false;
                break;
            }
        }
        return isFull;
    }

    public Position nextInColumn(int col) {
        Position pos = null;
        Position position = null;
        for (int i = 0; i < board.getHeight(); i++) {
            pos =  new Position(col, i);
            if (board.getCell(pos).isEmpty()) {
                position = pos;
            }
        }
        return position;
    }

    private boolean checkIfFull() {
        boolean isFull = true;
        for (int i = 0; i < board.getWidth(); i++) {
            for (int j = 0; j < board.getHeight(); j++) {
                Position position = new Position(i, j);
                if (board.getCell(position).isEmpty()) {
                    isFull = false;
                    break;
                }
            }
        }
        return isFull;
    }


    public boolean checkLine(int row, Player player) {
        StringBuilder string = new StringBuilder();
        String regex = Integer.toString(player.getNumber()).repeat(4);
        Pattern p = Pattern.compile(regex);

        for (int i = 0; i < board.getWidth(); i++) {
            Position pos = new Position(i, row);
            string.append(board.getCell(pos).getOwnerNumber());
        }

        Matcher m = p.matcher(string.toString());
        String[] result;
        if (m.find()) {
            result = string.toString().split(regex);
        } else {
            result = new String[0];
        }
        //System.out.println(Arrays.toString(result));
        return result.length > 0;
    }

    public boolean checkCol(int col, Player player) {
        StringBuilder string = new StringBuilder();
        String regex = Integer.toString(player.getNumber()).repeat(4);
        Pattern p = Pattern.compile(regex);

        for (int i = 0; i < board.getHeight(); i++) {
            Position pos = new Position(col, i);
            string.append(board.getCell(pos).getOwnerNumber());
        }

        Matcher m = p.matcher(string.toString());
        String[] result;
        if (m.find()) {
            result = string.toString().split(regex);
        } else {
            result = new String[0];
        }
        //System.out.println(Arrays.toString(result));
        return result.length > 0;
    }

    public boolean checkUpDiag(Position position, Player player) {
        StringBuilder string = new StringBuilder();
        String regex = Integer.toString(player.getNumber()).repeat(4);
        Pattern p = Pattern.compile(regex);

        for (int i = 0; i <= Math.min(position.getY(), board.getWidth() - 1 - position.getX()); i++) {
            Position pos = new Position(position.getX() + i, position.getY() - i);
            string.append(board.getCell(pos).getOwnerNumber());
        }

        Matcher m = p.matcher(string.toString());
        String[] result;
        if (m.find()) {
            result = string.toString().split(regex);
        } else {
            result = new String[0];
        }
        //System.out.println(Arrays.toString(result));
        return result.length > 0;
    }

    public boolean checkDownDiag(Position position, Player player) {
        StringBuilder string = new StringBuilder();
        String regex = Integer.toString(player.getNumber()).repeat(4);
        Pattern p = Pattern.compile(regex);

        for (int i = 0; i <= Math.min(board.getHeight() - 1 - position.getY(), board.getWidth()- 1 - position.getX()); i++) {
            Position pos = new Position(position.getX() + i, position.getY() + i);
            string.append(board.getCell(pos).getOwnerNumber());
        }

        Matcher m = p.matcher(string.toString());
        String[] result;
        if (m.find()) {
            result = string.toString().split(regex);
        } else {
            result = new String[0];
        }
        //System.out.println(Arrays.toString(result));
        return result.length > 0;
    }

    @Override
    protected boolean checkWin(Player player) {
        for (int i = 0; i < board.getHeight(); i++) {
            if (checkLine(i, player)) {
                return true;
            }
        }
        for (int i = 0; i < board.getWidth(); i++) {
            if (checkCol(i, player)) {
                return true;
            }
        }
        for (int i = 0; i < board.getHeight(); i++) {
            Position pos = new Position(0, i);
            if (checkUpDiag(pos, player)) {
                return true;
            }
        }
        for (int i = 1; i < board.getWidth(); i++) {
            Position pos = new Position(i, board.getHeight() - 1);
            if (checkUpDiag(pos, player)) {
                return true;
            }
        }
        for (int i = 0; i < board.getHeight(); i++) {
            Position pos = new Position(0, board.getHeight() - 1 - i);
            if (checkDownDiag(pos, player)) {
                return true;
            }
        }
        for (int i = 1; i < board.getWidth(); i++) {
            Position pos = new Position(i, 0);
            if (checkDownDiag(pos, player)) {
                return true;
            }
        }
        return false;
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
}
