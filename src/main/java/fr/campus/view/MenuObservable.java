package fr.campus.view;

import fr.campus.controller.MenuObserver;

public interface MenuObservable {
    public void addMenuObserver(MenuObserver menuObserver);
    public void removeMenuObserver(MenuObserver menuObserver);

    public void notifyQuitAsked();
    public void notifyStartGameAsked();
    public void notifyMoveAsked();
}
