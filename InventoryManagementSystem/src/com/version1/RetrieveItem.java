package com.version1;

public class RetrieveItem {
    private final Inventory inventory;

    public RetrieveItem(Inventory inventory) {
        this.inventory = inventory;
    }

    public void retrieveProduct(int id) {
        AddItem product = inventory.findProduct(id);

        if (product == null) {
            System.out.println("Product ID " + id + " was not found.");
        }else {
        	System.out.println(product);
        }	
    } 
}