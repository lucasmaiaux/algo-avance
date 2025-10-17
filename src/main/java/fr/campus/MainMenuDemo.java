package fr.campus;

import fr.campus.controller.MenuController;

/**
 * Classe de démonstration du pattern Observer pour le menu
 * Exécutez cette classe pour tester l'implémentation du pattern Observer
 */
public class MainMenuDemo {
    public static void main(String[] args) {
        MenuController menuController = new MenuController();
        menuController.run();
    }
}
