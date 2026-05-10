import java.util.Scanner;

import cli.CLI;
import controllers.TransactionController;
import services.TransactionService;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in);) {
            TransactionController tc = new TransactionController();
                
            TransactionService ts = null;
            while (ts == null) {
                String[] fileData = tc.handleAddFile();
                if (fileData[0] != null) {
                    try {
                        ts = new TransactionService(fileData[0], fileData[1]);
                        tc.setService(ts);
                        System.out.println("Success load file.\n");
                    } catch (Exception e) {
                        System.out.println("Failed to load file: " + e.getMessage() + ". Please try again.\n");
                    }
                }
            }
                
            boolean running = true;
            CLI.welcomeMessage();
            while (running) {
                CLI.showMenu();
                System.out.print("Pilih opsi (1-4): ");
                String choice = input.nextLine();
                CLI.validationMessage("Apakah anda yakin?");

                switch (choice) {
                    case "1":
                        tc.handleViewAllTransaction();
                        CLI.validationMessage("Kembali ke menu utama?");
                        break;
                    case "2":
                        System.out.println("\n");
                        tc.handleNewTransaction();
                        CLI.validationMessage("\nKembali ke menu utama?");
                        break;
                    case "3":                            
                        tc.handleShowTotal();
                        CLI.validationMessage("\nKembali ke menu utama?");
                        break;
                    default:
                        tc.handleSave();
                        running = false;
                        break;                    
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
