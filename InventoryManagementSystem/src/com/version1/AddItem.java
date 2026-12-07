package com.version1;

public class AddItem {
    private final int id;
    private final String prname;
    private final int pQuant;

    public AddItem(int id, String prname, int pQuant) {
        this.id = id;
        this.prname = prname;
        this.pQuant = pQuant;
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + prname + ", Quantity: " + pQuant;
    }
}