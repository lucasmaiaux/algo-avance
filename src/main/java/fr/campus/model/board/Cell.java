package fr.campus.model.board;

import fr.campus.model.player.Player;

import java.io.Serializable;

public class Cell implements Serializable {

    private Player owner;

    public Cell() {
        this.owner = null;
    }

    public Player getOwner() {
        return owner;
    }

    public int getOwnerNumber() {
        if (owner == null) {
            return 0;
        }
        else {
            return owner.getRepresentation().getNumber();
        }
    }

    public void setOwner(Player player) {
        if (!isEmpty()) {
            throw new IllegalStateException("Case déjà occupée");
        }
        this.owner = player;
    }

    public boolean isEmpty() {
        return owner == null;
    }

    public void clear() {
        this.owner = null;
    }

    public String getDisplayRepresentation() {
        if (isEmpty()) {
            return "   ";
        } else {
            return owner.getRepresentation().getRepresentation();
        }
    }

    public boolean isOwnedBy(Player player) {
        return owner == player;
    }

}
