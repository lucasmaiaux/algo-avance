package fr.campus.model.game;

import fr.campus.model.game.gomoku.Gomoku;
import fr.campus.model.game.puissance4.Puissance4;
import fr.campus.model.game.tictactoe.TicTacToe;

public class GameFactory
{
    public static Game CreateGame(GameType gameType)
    {
        return switch (gameType) {
            case TicTacToe -> new TicTacToe();
            case Puissance4 -> new Puissance4();
            case Gomoku -> new Gomoku();
        };
    }
}
