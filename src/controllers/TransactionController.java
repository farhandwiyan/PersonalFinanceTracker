package controllers;

import java.util.Scanner;

import services.TransactionService;

public class TransactionController {
    private TransactionService ts;
    private Scanner input;

    public TransactionController() {
        this.input = new Scanner(System.in);
    }

    public TransactionController(TransactionService service) {
        this.ts = service;
        this.input = new Scanner(System.in);
    }

    public void setService(TransactionService service) {
        this.ts = service;
    }

    public String[] handleAddFile() throws Exception{
        try {
            System.out.print("Masukkan Path File (contoh: data/finance.csv): ");
            String filePath = input.nextLine();

            System.out.print("Masukkan Separator (contoh: ; atau ,): ");
            String separator = input.nextLine();

            if (filePath.isEmpty() || separator.isEmpty()) {
                System.out.println("Path or separator does not empty.");
                return new String[]{null, null};
            }
            
            String[] data = {filePath, separator};
            return data;
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            String[] data = {null, null};
            return data;
        }   
   }

    public void handleNewTransaction() {
            System.out.println("\n--- Add New Transaction ---");

            System.out.print("Name : ");
            String name = input.nextLine();

            System.out.print("Category : ");
            String category = input.nextLine();

            System.out.print("Description : ");
            String description = input.nextLine();

            System.out.print("Expanse : ");
            String expanse = input.nextLine();

            boolean success = ts.addTransaction(name, category, description, expanse);

            if (success) {
                System.out.println("\nResult: Transaction recorded successfully!");
            } else {
                System.out.println("\nResult: Failed to add transaction. Please check your input.");
            }

    }

    public void handleViewAllTransaction() {
        System.out.println("\n--- Your Transaction History ---");
        ts.getAllTransaction();
    }

    public void handleShowTotal() {
        System.out.println("\n--- Your Total Expanses ---");
        ts.getTotalExpense();
    }

    public void handleSave() {
        ts.saveData();
        System.out.println("Success save data.");
    }
}
