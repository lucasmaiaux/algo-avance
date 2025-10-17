package fr.campus.controller;

import fr.campus.view.InteractionUtilisateur;

/**
 * Exemple de contrôleur qui observe les événements du menu
 * Cette classe implémente MenuObserver et réagit aux événements de l'utilisateur
 */
public class MenuController implements MenuObserver {
    private InteractionUtilisateur interactionUtilisateur;
    private boolean isRunning;

    public MenuController() {
        this.interactionUtilisateur = new InteractionUtilisateur();
        this.isRunning = true;

        // S'enregistrer comme observer
        this.interactionUtilisateur.addMenuObserver(this);
    }

    /**
     * Boucle principale qui affiche le menu et attend les actions de l'utilisateur
     */
    public void run() {
        System.out.println("Bienvenue dans le système de jeu !");

        while (isRunning) {
            interactionUtilisateur.displayMainMenu();
        }

        System.out.println("Au revoir !");
    }

    @Override
    public void onQuitAsked() {
        System.out.println("[MenuController] Demande de quitter détectée");
        isRunning = false;
    }

    @Override
    public void onStartGameAsked() {
        System.out.println("[MenuController] Demande de démarrer un jeu détectée");
        // Ici vous pourriez lancer le GameController ou faire d'autres actions
        System.out.println("Lancement d'une nouvelle partie...");
        // Exemple : GameController gameController = new GameController();
        //           gameController.play();
    }

    @Override
    public void onMoveAsked() {
        System.out.println("[MenuController] Demande de jouer un coup détectée");
        // Ici vous pourriez traiter le coup
        System.out.println("Traitement du coup...");
    }
}
