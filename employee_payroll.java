import java.util.Scanner;

class Employee {
    protected String name;
    protected double salary;

    public Employee() {
        this.name = "Unknown";
        this.salary = 0.0;
    }

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double calculateBonus() {
        return 0.0; 
    }

    public double calculateBonus(double percentage) {
        return this.salary * (percentage / 100);
    }

    public double calculateBonus(int fixedAmount) {
        return fixedAmount;
    }
}

class Manager extends Employee {
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return this.salary * 0.20;
    }
}

class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return this.salary * 0.10;
    }
}

class Intern extends Employee {
    public Intern(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return 500.0; 
    }
}

public class employee_payroll {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee emp = null;

        System.out.println("--- Employee Bonus System ---");
        System.out.println("1. Manager");
        System.out.println("2. Developer");
        System.out.println("3. Intern");
        System.out.print("Select role: ");
        int role = scanner.nextInt();

        scanner.nextLine(); 
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Base Salary: ");
        double salary = scanner.nextDouble();

        switch (role) {
            case 1:
                emp = new Manager(name, salary);
                break;
            case 2:
                emp = new Developer(name, salary);
                break;
            case 3:
                emp = new Intern(name, salary);
                break;
            default:
                System.out.println("Invalid role selected.");
                System.exit(0);
        }

        System.out.println("\n--- Calculating Bonus for " + emp.getClass().getSimpleName() + " ---");
        System.out.println("Standard Role Bonus (Overridden): $" + emp.calculateBonus());

        System.out.println("\n--- Manual Overrides (Overloading) ---");
        System.out.println("1. Give Custom Percentage");
        System.out.println("2. Give Fixed Amount");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter percentage (e.g. 15 for 15%): ");
            double pct = scanner.nextDouble();
            System.out.println("Custom Percentage Bonus: $" + emp.calculateBonus(pct));
        } else if (choice == 2) {
            System.out.print("Enter fixed amount: ");
            int amt = scanner.nextInt();
            System.out.println("Fixed Amount Bonus: $" + emp.calculateBonus(amt));
        }

        scanner.close();
    }
}