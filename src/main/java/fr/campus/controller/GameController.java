package fr.campus.controller;

import fr.campus.data.GameSerialization;
import fr.campus.data.Persistence;
import fr.campus.model.board.Position;
import fr.campus.model.game.BoardGame;
import fr.campus.model.game.Game;
import fr.campus.model.game.GameFactory;
import fr.campus.model.game.GameType;
import fr.campus.model.game.gomoku.Gomoku;
import fr.campus.model.game.puissance4.Puissance4;
import fr.campus.model.game.tictactoe.TicTacToe;
import fr.campus.model.move.Move;
import fr.campus.model.move.PositionMove;
import fr.campus.model.player.PlayerAI;
import fr.campus.model.player.Player;
import fr.campus.view.GameView;
import fr.campus.visitor.DisplayVisitor;

import java.io.File;

public class GameController {
    private GameView view;
    private Game game;
    private DisplayVisitor displayVisitor;
    private GameState state;
    private Persistence persistence;

    public GameController() {
        this.view = new GameView();
        this.displayVisitor = new DisplayVisitor(view);
        this.state = GameState.GAME_SELECTION;
    }

    public void play() {
        while (state != GameState.EXIT) {
            switch (state) {
                case GAME_SELECTION -> handleGameSelection();
                case SAVE_SELECTION -> handleSavedGame();
                case MODE_SELECTION -> handleModeSelection();
                case GAME_INIT -> handleGameInit();
                case PLAYING -> handlePlaying();
                case GAME_OVER -> handleGameOver();
            }
        }
    }

    // Choix du jeu de plateau
    private void handleGameSelection() {
        int choice = view.gameSelection();

        game = switch (choice) {
            case 1 -> GameFactory.CreateGame(GameType.TicTacToe);
            case 2 -> GameFactory.CreateGame(GameType.Puissance4);
            case 3 -> GameFactory.CreateGame(GameType.Gomoku);
            default -> GameFactory.CreateGame(GameType.TicTacToe);
        };
        state = GameState.SAVE_SELECTION;
    }

    // Choix de reprise de la sauvegarde précédente
    private void handleSavedGame() {
        int choice = 0;
        String filename;
        if (game instanceof Puissance4) {
            filename = "puissance4.txt";
            File f = new File(filename);
            if(f.exists() && !f.isDirectory()) {
                choice = view.savedGameSelection();
            }
        }
        else if (game instanceof Gomoku) {
            filename = "gomoku.txt";
            File f = new File(filename);
            if(f.exists() && !f.isDirectory()) {
                choice = view.savedGameSelection();
            }
        }
        else {
            filename = "tictactoe.txt";
            File f = new File(filename);
            if(f.exists() && !f.isDirectory()) {
                choice = view.savedGameSelection();
            }
        }

        if (choice == 2) {
            game = persistence.readGame(filename);
        }

        state = GameState.MODE_SELECTION;
    }

    // Choix du mode de jeu (2 joueurs, 1 vs IA, IA vs IA)
    private void handleModeSelection() {
        int gameMode = view.gameModeSelection();
        game.initGame(gameMode);
        state = GameState.GAME_INIT;
    }

    // Affichage du plateau (vide)
    private void handleGameInit() {
        game.accept(displayVisitor);
        state = GameState.PLAYING;
    }

    // 1 tour de jeu
    private void handlePlaying() {
        Move move = obtainMove();
        applyMove(move);

        persistence.createGame(game);

        game.accept(displayVisitor);

        if (game.isGameOver()) {
            state = GameState.GAME_OVER;
        }
    }

    // Affichage écran de fin
    private void handleGameOver() {
        view.displayWinningScreen(game.getWinner());
        state = GameState.EXIT;
    }


    private Move obtainMove() {
        Player currentPlayer = game.getCurrentPlayer();

        // Si joueur actuel = IA
        if (currentPlayer instanceof PlayerAI playerAI) {
            customDelay(1000);

            // Pour IA de jeu de plateau
            if (game instanceof BoardGame boardGame) {
                Position positionAI = playerAI.generateMove(boardGame.getBoard());
                return new PositionMove(positionAI);
            }
            throw new UnsupportedOperationException("Type de jeu non supporté pour l'IA");
        }
        // Sinon si joueur actuel = Humain
        else {
            return obtainHumanMove();
        }
    }

    private Move obtainHumanMove() {
        if (!(game instanceof BoardGame boardGame)) {
            throw new UnsupportedOperationException("Type de jeu non supporté");
        }

        Move move = null;
        while (move == null) {
            try {
                Position position = view.getUserPosition(boardGame.getBoard());
                move = new PositionMove(position);

                if (!move.isValid(game)) {
                    view.displayError("Coup invalide");
                    move = null;
                }
            } catch (IllegalArgumentException e) {
                view.displayError(e.getMessage());
                move = null;
            }
        }
        return move;
    }

    private void applyMove(Move move) {
        try {
            game.applyMove(move);
        } catch (IllegalArgumentException e) {
            view.displayError(e.getMessage());
        }
    }

    public void setPersistence(Persistence persistence) {
        this.persistence = persistence;
    }

    private void customDelay(int delay) {
        try {
            Thread.sleep(delay);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

}
