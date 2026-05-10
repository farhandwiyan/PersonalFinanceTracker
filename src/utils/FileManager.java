package utils;

import models.Transaction;
import models.Category;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileManager {
    public static List<Transaction> readTransactions(String fileName, String separator) throws Exception {
        List<Transaction> transactions = new ArrayList<>();
        File f = new File(fileName);

        try (Scanner row = new Scanner(f)) {
            // skip header 
            if (row.hasNextLine()) row.nextLine();

            while (row.hasNextLine()) {
                String[] column = row.nextLine().split(separator);
                Category.addCategory(column[2]);
                Transaction T = new Transaction(column[0], column[1], column[2], column[3], Double.parseDouble(column[4]));
                transactions.add(T);
            }
        }

        return transactions;
    }

    public static void writeTransactions(String filename,String separator,  List<Transaction> transactions) {
        try (FileWriter w = new FileWriter(filename)) {
            w.write("Time;Name;Category;Description;Expense\n");
            for (Transaction T : transactions) {
                w.write(T.getTime() + ";" + T.getName() + separator + T.getCategory() + separator + T.getDescription() + separator + T.getExpense() + "\n");
            }
            w.close();
            Category.clearCategory();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

    }
}
