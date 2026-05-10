package models;

import java.util.HashSet;
import java.util.Set;

public class Category {
    private static Set<String> categories = new HashSet<>();

    public static void addCategory(String newCategory) {
        categories.add(newCategory);
    }

    public static void clearCategory() {
        categories.clear();
    }

    public static boolean isMember(String name) {
        return categories.contains(name);
    }

    public static void showCategory() {
        int index = 1;
        for (String c : categories) {
            System.out.print(index + ". " + c);
            index++;
        }
    }
}
