package fr.campus.model.board;

public enum CellState {
    EMPTY ("   ", 0),
    PLAYER_1 (" O ", 1),
    PLAYER_2 (" X ", 2);

    public final String representation;
    public final int number;

    CellState(String representation, int number){
        this.representation = representation;
        this.number = number;
    }

    public String getRepresentation(){
        return representation;
    }

    public int getNumber(){
        return number;
    }
}
