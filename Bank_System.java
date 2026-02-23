/*Create a base class Account with attributes: accountNumber, balance. Add a constructor to initialize values.
Create subclasses SavingsAccount and CurrentAccount that inherit Account. Implement method overloading for deposit() 
(e.g., deposit with int or double). Implement method overriding for withdraw() in subclasses with different rules 
(e.g., savings has minimum balance, current has overdraft).*/

import java.util.Scanner;

class BankSystem2 {
    protected int accountNumber;
    protected double balance;

    public BankSystem2(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited (int): " + amount + ", New Balance: " + balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited (double): " + amount + ", New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Insufficient funds. Current Balance: " + balance);
        }
    }
}

class SavingsAccount extends BankSystem2 {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount); 
        } else {
            System.out.println("Transaction Failed: Must maintain minimum balance of " + MIN_BALANCE);
        }
    }
}

class CurrentAccount extends BankSystem2 {
    private static final double OVERDRAFT_LIMIT = 1000.0;

    public CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance + OVERDRAFT_LIMIT >= amount) {
            balance -= amount;
            System.out.println("Overdraft Withdraw: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Transaction Failed: Overdraft limit exceeded.");
        }
    }
}

public class Bank_System {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        BankSystem2 myAccount = null;

        System.out.println("Enter account type (savings/current): ");
        String accountType = input.nextLine();

        System.out.println("Enter account number: ");
        int accountNumber = input.nextInt();

        System.out.println("Enter initial balance: ");
        double initialBalance = input.nextDouble();

        // Initialize the specific object based on user input
        if (accountType.equalsIgnoreCase("savings")) {
            myAccount = new SavingsAccount(accountNumber, initialBalance);
        } else if (accountType.equalsIgnoreCase("current")) {
            myAccount = new CurrentAccount(accountNumber, initialBalance);
        } else {
            System.out.println("Invalid account type.");
            System.exit(0);
        }

        System.out.println("--- Account Created ---");

        System.out.println("Enter amount to deposit (integer): ");
        int depInt = input.nextInt();
        myAccount.deposit(depInt); 

        System.out.println("Enter amount to withdraw: ");
        double withAmt = input.nextDouble();
        myAccount.withdraw(withAmt); // Calls the specific version (Savings or Current) logic

        input.close();
    }
}