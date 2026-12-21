package assignment_08;

import java.util.Scanner;

public class TaskE {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = input.nextInt();
        BankAccount u = new BankAccount(sum);
        int itn = input.nextInt();
        for (int i = 0; i < itn; i++) {
            String opr = input.next();
            int blnc = input.nextInt();
            if (opr.equals("deposit")) u.deposit(blnc);
            else if (opr.equals("withdraw")) u.withdraw(blnc);
        }
        System.out.println(u.balance);
    }
}

class BankAccount {
    int accountNumber, balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }
}