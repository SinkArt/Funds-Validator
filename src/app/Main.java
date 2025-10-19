package app;

import java.util.Scanner;

public class Main {

    static double balance;

    public static void main(String[] args) {

        balance = getBalance();

        double purchaseAmount = getAmount();
        try {
            validateAmount(balance, purchaseAmount);
        } catch (FundsException ex)
        {
            System.out.println(ex.getMessage());
        }
    }
    private static double getBalance() {
        return 1000.00;
    }

    private static double getAmount() {
        System.out.printf("Balance is USD %.2f%n" +
                "Enter purchase amount, USD: ", balance);

        Scanner scanner = new Scanner(System.in);
        double amount = scanner.nextDouble();
        scanner.close();
        return amount;
    }

    private static void validateAmount(double currentBalance, double withdrawal)
            throws FundsException {

        if (withdrawal > currentBalance) {
            throw new FundsException("Insufficient funds!");
        } else {
            balance = getNewBalance(currentBalance, withdrawal);

            System.out.printf("Funds are OK. Purchase paid%nBalance is USD %.2f%n", balance);
        }
    }
    private static double getNewBalance(double currentBalance, double withdrawal) {
        return currentBalance - withdrawal;
    }
}