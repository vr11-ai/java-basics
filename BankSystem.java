import java.util.Scanner;

interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount); 
    void displayBalance();       
}

class SavingsAccount implements BankAccount {
    private double balance; // Standard lowercase
    private final double MIN_BALANCE = 500; // Standard uppercase for constants

    public SavingsAccount(double initialDeposit) {
        if (initialDeposit >= MIN_BALANCE) {
            this.balance = initialDeposit;
        } else {
            System.out.println("Initial deposit must be at least " + MIN_BALANCE);
            this.balance = 0;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Savings: Deposited " + amount);
        }
    }

    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings: Withdrew " + amount);
        } else {
            System.out.println("Savings: Withdrawal denied. Min balance is " + MIN_BALANCE);
        }
    }
    public void displayBalance() {
        System.out.println("Savings Account Balance: " + balance);
    }
}

class CurrentAccount implements BankAccount {
    private double balance;
    private final double OVERDRAFT_LIMIT = 2000.0;

    public CurrentAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Current: Deposited " + amount);
        }
    }

    public void withdraw(double amount) {
        if (balance + OVERDRAFT_LIMIT >= amount) {
            balance -= amount;
            System.out.println("Current: Withdrew " + amount);
        } else {
            System.out.println("Current: Overdraft limit exceeded!");
        }
    }

    public void displayBalance() {
        System.out.println("Current Account Balance: " + balance);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Select Account Type: (1) Savings (2) Current");
        int choice = input.nextInt();
        BankAccount myAccount;

        if (choice == 1) {
            System.out.print("Enter initial deposit for Savings (Min 500): ");
            double deposit = input.nextDouble();
            myAccount = new SavingsAccount(deposit);
        } else {
            System.out.print("Enter initial balance for Current Account: ");
            double balance = input.nextDouble();
            myAccount = new CurrentAccount(balance);
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit\n2. Withdraw\n3. Balance Inquiry\n4. Exit");
            System.out.print("Choose option: ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dAmount = input.nextDouble();
                    myAccount.deposit(dAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wAmount = input.nextDouble();
                    myAccount.withdraw(wAmount);
                    break;
                case 3:
                    myAccount.displayBalance();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using our bank!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        input.close();
    }
}