package fr.campus.view;

import fr.campus.model.board.Position;
import fr.campus.model.game.Board;
import fr.campus.model.player.Player;

public class GameView {

    public GameView() {
    }

    public int gameSelection() {
        int userChoice = 0;
        do {
            System.out.println("Choisir un jeu :");
            System.out.println("1 - Morpion (TicTacToe)");
            System.out.println("2 - Puissance4");
            System.out.println("3 - Gomoku");

            userChoice = InteractionUtilisateur.getUserChoice();

            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Entrez un chiffre entre 1 et 3");
            }
        } while ((userChoice < 1) || (userChoice > 3));
        
        return userChoice;
    }

    public int gameModeSelection() {
        int userChoice = 0;
        do {
            System.out.println("Choisir mode de jeu :");
            System.out.println("1 - Joueur vs Joueur");
            System.out.println("2 - Joueur vs IA");
            System.out.println("3 - IA vs IA");

            userChoice = InteractionUtilisateur.getUserChoice();

            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Entrez un chiffre entre 1 et 3");
            }
        } while ((userChoice < 1) || (userChoice > 3));

        return userChoice;
    }

    public int savedGameSelection() {
        int userChoice = 0;

        do {
            System.out.println("Une sauvegarde a été trouvée pour ce jeu, voulez vous la charger ?");
            System.out.println("1 - Non, Créer nouvelle partie");
            System.out.println("2 - Oui, Charger partie");

            userChoice = InteractionUtilisateur.getUserChoice();

            if (userChoice < 1 || userChoice > 2) {
                System.out.println("Entrez un chiffre entre 1 et 2");
            }
        } while ((userChoice < 1) || (userChoice > 2));

        return userChoice;
    }

    public Position getUserPosition(Board board) {
        System.out.println("Entrez votre coup (x y):");
        return InteractionUtilisateur.getUserPosition(board);
    }

    public void displayNewPlayerTurnSingle() {
        System.out.println("Saisissez un nombre entier");
    }

    public void displayNewPlayerTurnDouble() {
        System.out.println("Saisissez deux nombres entiers (exemple : \"1 1\")");
    }

    public void displayError(String message) {
        System.out.println("Erreur: " + message);
    }

    public void displayBoard(Board board) {
        StringBuilder border = new StringBuilder("-");
        border.append("----".repeat(board.getWidth()));

        for (int i = 0; i < board.getHeight(); i++) {
            System.out.println(border);
            for (int j = 0; j < board.getWidth(); j++) {
                Position position = new Position(j, i);
                System.out.print("|" + board.getCell(position).getDisplayRepresentation());
            }
            System.out.println("|");
        }
        System.out.println(border);
    }

    public void displayWinningScreen(Player winner) {
        System.out.println("Partie terminée !");
        if (winner != null) {
            System.out.println("Le joueur " + winner.getRepresentation() + " a gagné!");
        } else {
            System.out.println("Match nul");
        }
    }
}
