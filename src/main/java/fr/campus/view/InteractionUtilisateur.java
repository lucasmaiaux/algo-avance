package fr.campus.view;

import fr.campus.controller.MenuObserver;
import fr.campus.model.board.Position;
import fr.campus.model.game.Board;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InteractionUtilisateur implements MenuObservable{
    private List<MenuObserver> observers = new ArrayList<>();
    private static final Scanner clavier = new Scanner(System.in);

    public void displayMainMenu() {
        int choice = 0;
        do {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1 - Démarrer une partie");
            System.out.println("2 - Jouer un coup");
            System.out.println("3 - Quitter");
            System.out.print("Votre choix : ");

            try {
                choice = clavier.nextInt();

                switch (choice) {
                    case 1 -> notifyStartGameAsked();
                    case 2 -> notifyMoveAsked();
                    case 3 -> notifyQuitAsked();
                    default -> System.out.println("Erreur: Entrez un chiffre entre 1 et 3");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erreur: Veuillez entrer un nombre valide");
                clavier.nextLine();
                choice = 0;
            }
        } while (choice < 1 || choice > 3);
    }

    public static int getUserChoice() {
        int userChoice = clavier.nextInt();
        return userChoice;

    }

    public static Position getUserPosition(Board board) {
        try {
            int x = clavier.nextInt();
            int y = clavier.nextInt();
            Position pos = new Position(x, y);

            if (!pos.isValid(board.getWidth(), board.getHeight())) {
                throw new IllegalArgumentException("Entiers hors limites (entre 0 et " + (board.getWidth() - 1) + ")");
            } else if (!board.getCell(pos).isEmpty()) {
                throw new IllegalArgumentException("Case déjà occupée");
            }
            return pos;
        } catch (java.util.InputMismatchException e) {
            clavier.nextLine();
            throw new IllegalArgumentException("Format invalide, veuillez entrer deux entiers séparés par un espace");
        }
    }

    public static int getUserPositionPuissance4(Board board) {
        try {
            int col = clavier.nextInt();

            if (col < 0 || col >= board.getWidth()) {
                throw new IllegalArgumentException("Entiers hors limites (entre 0 et " + (board.getWidth() - 1) + ")");
            }
            return col;
        } catch (java.util.InputMismatchException e) {
            clavier.nextLine();
            throw new IllegalArgumentException("Format invalide, veuillez entrer deux entiers séparés par un espace");
        }
    }

    @Override
    public void addMenuObserver(MenuObserver menuObserver) {
        observers.add(menuObserver);
    }

    @Override
    public void removeMenuObserver(MenuObserver menuObserver) {
        observers.remove(menuObserver);
    }

    @Override
    public void notifyQuitAsked() {
        for (MenuObserver observer : observers) {
            observer.onQuitAsked();
        }
    }

    @Override
    public void notifyStartGameAsked() {
        for (MenuObserver observer : observers) {
            observer.onStartGameAsked();
        }
    }

    @Override
    public void notifyMoveAsked() {
        for (MenuObserver observer : observers) {
            observer.onMoveAsked();
        }
    }
}
