package view;

import model.Account;

import java.util.Scanner;

public class AccountView {

    private final static Scanner scanner = new Scanner(System.in);

    public Account showAccountCreation() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your balance: ");
        Double balance = Double.parseDouble(scanner.nextLine());

        return new Account(name, balance);
    }

}
