package fr.campus.data;

import fr.campus.model.game.Board;
import fr.campus.model.game.Game;
import fr.campus.model.game.gomoku.Gomoku;
import fr.campus.model.game.puissance4.Puissance4;
import fr.campus.model.game.tictactoe.TicTacToe;
import fr.campus.model.move.Move;
import fr.campus.model.player.Player;

import java.io.*;

public class GameSerialization implements Persistence {
    @Override
    public void createPlayer(Player player) {
        try {
            FileOutputStream fileOut = new FileOutputStream("player.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(player);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in /tmp/player.txt");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @Override
    public Player readPlayer() {
        Player player = null;
        try {
            FileInputStream fileIn = new FileInputStream("player.txt");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            player = (Player) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            System.out.println("Player class not found");
            c.printStackTrace();
        }
        return player;
    }

    @Override
    public void updatePlayer(Player player) {

    }

    @Override
    public void deletePlayer(Player player) {

    }

    @Override
    public void createBoard(Board board) {
        try {
            FileOutputStream fileOut = new FileOutputStream("board.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(board);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in /tmp/board.txt");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @Override
    public Board readBoard() {
        Board board = null;
        try {
            FileInputStream fileIn = new FileInputStream("board.txt");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            board = (Board) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            System.out.println("Board class not found");
            c.printStackTrace();
        }
        return board;
    }

    @Override
    public void updateBoard(Board board) {

    }

    @Override
    public void deleteBoard() {

    }

    @Override
    public void createMoves(Move move) {
        try {
            FileOutputStream fileOut = new FileOutputStream("move.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(move);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in /tmp/move.txt");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @Override
    public Move readMoves() {
        Move move = null;
        try {
            FileInputStream fileIn = new FileInputStream("move.txt");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            move = (Move) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            System.out.println("Move class not found");
            c.printStackTrace();
        }
        return move;
    }

    @Override
    public void createGame(Game game) {
        try {
            FileOutputStream fileOut = null;
            String filename = null;

            if (game instanceof TicTacToe) {
                filename = "tictactoe.txt";
                fileOut = new FileOutputStream(filename);
            } else if (game instanceof Puissance4) {
                filename = "puissance4.txt";
                fileOut = new FileOutputStream(filename);
            } else if (game instanceof Gomoku) {
                filename = "gomoku.txt";
                fileOut = new FileOutputStream(filename);
            }
            else {
                return;
            }

            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(game);
            out.close();
            fileOut.close();
            System.out.println("Partie enregistrée dans " + filename);
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    @Override
    public Game readGame(String filename) {
        Game game = null;
        try {
            FileInputStream fileIn = new FileInputStream(filename);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            game = (Game) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            System.out.println("Game class not found");
            c.printStackTrace();
        }
        return game;
    }

    @Override
    public void deleteGame() {

    }
}
