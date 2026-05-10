package models;

import java.time.LocalDate;

public class Transaction {
    private final LocalDate time;
    private String name;
    private String category;
    private String description;
    private double expense;

    public Transaction(String time, String name, String category, String description, double expense) {
        this.time = LocalDate.parse(time);
        this.name = name;
        setCategory(category);
        this.description = description;
        setExpense(expense);
    }

    public Transaction(String name, String category, String description, double expense) {
        this.time = LocalDate.now();
        this.name = name;
        setCategory(category);
        this.description = description;
        setExpense(expense);
    }

    public LocalDate getTime() {
        return this.time;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        if (Category.isMember(category)) {
            this.category = category;
        } else {
            System.out.println("Category failed to add. Please check the category.");
        }
    }

    public String getDescription() {
        if (this.description == null || this.description.trim().isEmpty()) {
            return "No description";
        } else {
            return this.description;
        }
    }

    public void setDescription(String desc) {
        this.description = desc;
    }

    public double getExpense() {
        return this.expense;
    }

    public void setExpense(double expense) {
        if (expense > 0) {
            this.expense = expense;
        } else {
            System.out.println("Expense failed to add. Please check the nominal again.");
        }
    }

    public void info() {
        System.out.println("--- Transaction Info ---");
        System.out.println("Time: " + getTime());
        System.out.println("Name: " + getName());
        System.out.println("Category: " + getCategory());
        System.out.println("Description: " + getDescription());
        System.out.println("Expense: " + getExpense());
        System.out.println("------------------------");
    }

}
