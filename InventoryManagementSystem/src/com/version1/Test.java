package com.version1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();
        RetrieveItem retrieveItem = new RetrieveItem(inventory);

        while (true) {
            System.out.println("\n************************");
            System.out.println("1. Add to the inventory");
            System.out.println("2. Retrieve product");
            System.out.println("3. Check available space");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
            case 1: {
                try {
                    System.out.print("Enter product ID: ");
                    if (!sc.hasNextInt()) {
                        throw new InputMismatchException();
                    }
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    if(name.isBlank()) {
                    	System.out.println("Name should not be empty ");
                    	break;
                    }

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    inventory.addProduct(id, name, quantity);
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println("Enter a valid product ID or quantity.");
                }
                break;
            }

            case 2: {
                try {
                    System.out.print("Enter product ID: ");
                    if (!sc.hasNextInt()) {
                        throw new InputMismatchException();
                    }
                    int id = sc.nextInt();
                    sc.nextLine();
                    retrieveItem.retrieveProduct(id);
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println("Enter a valid product ID using digits only.");
                }
                break;
            }

            case 3: {
                int availableSpace = inventory.getAvailableSpace();

                if (availableSpace == 0) {
                    System.out.println("Inventory full.");
                } else {
                    System.out.println("Available space: " + availableSpace + " units");
                }
                break;
            }
                case 4:
                    System.out.println("Exiting inventory system.");
                    sc.close();
                    return;

                default:
                    System.out.println("Please choose a number from 1 to 4.");
            }
        }
    }
}