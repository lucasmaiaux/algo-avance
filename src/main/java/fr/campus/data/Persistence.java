package fr.campus.data;

import fr.campus.model.game.Board;
import fr.campus.model.game.Game;
import fr.campus.model.move.Move;
import fr.campus.model.player.Player;

public interface Persistence {
    public void createPlayer(Player player);
    public Player readPlayer();
    public void updatePlayer(Player player);
    public void deletePlayer(Player player);

    public void createBoard(Board board);
    public Board readBoard();
    public void updateBoard(Board board);
    public void deleteBoard();

    public void createMoves(Move move);
    public Move readMoves();

    public void createGame(Game game);
    public Game readGame(String filename);
    public void deleteGame();
}
