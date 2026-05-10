package cli;

import java.util.Scanner;

public class CLI {
    static Scanner input = new Scanner(System.in);

    public static void welcomeMessage() {
        System.out.println("===========================================");
        System.out.println("   WELCOME TO PERSONAL FINANCE TRACKER   ");
        System.out.println("===========================================");
        System.out.println("Catat setiap pengeluaranmu untuk masa depan");
        System.out.println("yang lebih terencana!");
    }

    public static void showMenu() {
        System.out.println("\n--------- MAIN MENU ---------");
        System.out.println("1. Lihat Semua Transaksi");
        System.out.println("2. Tambah Transaksi Baru");
        System.out.println("3. Hitung Total Pengeluaran");
        System.out.println("4. Keluar");
        System.out.println("-----------------------------");
    }

    public static void showTitle(String msg) {
        System.out.println("\n--- " + msg + " ---");
    }

    public static void validationMessage(String msg) {
        System.out.print(msg + " y/n: ");
        String validation = input.nextLine();
        validation.equalsIgnoreCase("y");
    }
}
