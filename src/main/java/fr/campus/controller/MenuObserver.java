package fr.campus.controller;

public interface MenuObserver {
    public void onQuitAsked();
    public void onStartGameAsked();
    public void onMoveAsked();
}
