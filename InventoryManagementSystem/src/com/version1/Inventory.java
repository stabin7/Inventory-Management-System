package com.version1;
import java.util.LinkedHashMap;
import java.util.Map;

public class Inventory {
    private final int CAPACITY = 500;
    private final Map<Integer, AddItem> products = new LinkedHashMap<>();
    private int totalQuantity = 0;
    public void addProduct(int id, String prname, int pQuant) {
        if (pQuant <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists.");
            return;
        }
        int remainingSpace = getAvailableSpace();
        if (remainingSpace == 0) {
            System.out.println("Inventory full.");
           return;
        }else if (pQuant > remainingSpace) {
            System.out.println("Only " + remainingSpace + " units can be added.");
            return;
        } 
        AddItem product = new AddItem(id, prname, pQuant);
        products.put(id, product);
        totalQuantity += pQuant;

        System.out.println("Product added successfully.");
        }
    	public AddItem findProduct(int id) {
        return products.get(id);
    }
    	public int getAvailableSpace() {
    	    return CAPACITY - totalQuantity;
    	}
}