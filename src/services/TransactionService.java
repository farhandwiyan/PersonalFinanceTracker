package services;

import java.util.List;

import models.Category;
import models.Transaction;
import utils.FileManager;

public class TransactionService {
    private List<Transaction> transactions;
    private String fileName;
    private String separator;

    public TransactionService(String fileName, String separator) throws Exception {
        this.fileName = fileName;
        this.separator = separator;
        this.transactions = FileManager.readTransactions(fileName, separator);
    }

    public boolean addTransaction(String name, String category, String description, String expanse) {
        try {
            double exp = Double.parseDouble(expanse);
            
            if (exp <= 0) {
                System.out.println("Please check the nominal again.");
                return false;
            }

            if (!Category.isMember(category)) {
                Category.addCategory(category);
            }

            Transaction T = new Transaction(name, category, description, exp);
            transactions.add(T);
            
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public void getAllTransaction() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            int index = 1;
            for (Transaction T : transactions) {
                System.out.print(index + ". "); T.info();
                System.out.println();
                index++;
            }
        }
    }

    public void getTotalExpense() {
        double total = 0;
        for (Transaction T : transactions) {
            total += T.getExpense();
        }

        System.out.println("Total expense: " + total);
    }

    public void saveData() {
        FileManager.writeTransactions(fileName, separator, transactions);
    }
}
