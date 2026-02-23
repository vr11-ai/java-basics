import java.util.Scanner;

// Base class
class Book {
    protected String title;
    protected String author;
    protected double price;
    protected double discountAmount;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.discountAmount = 0.0;
    }

    // Overloaded method: Percentage
    public void applyDiscount(double percentage) {
        this.discountAmount = this.price * (percentage / 100.0);
        System.out.println("Applied " + percentage + "% discount to '" + title + "'.");
    }

    // Overloaded method: Fixed amount
    public void applyDiscount(int fixedAmount) {
        this.discountAmount = fixedAmount;
        System.out.println("Applied $" + fixedAmount + " fixed discount to '" + title + "'.");
    }

    public double getFinalPrice() {
        return this.price - this.discountAmount;
    }

    public void displayInfo() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Base Price: $" + price);
    }
}

// Subclass: EBook
class EBook extends Book {
    private double downloadFee;

    public EBook(String title, String author, double price, double downloadFee) {
        super(title, author, price);
        this.downloadFee = downloadFee;
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() + downloadFee;
    }
}

// Subclass: PrintedBook
class PrintedBook extends Book {
    private double shippingCost;

    public PrintedBook(String title, String author, double price, double shippingCost) {
        super(title, author, price);
        this.shippingCost = shippingCost;
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() + shippingCost;
    }
}

// Main class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book userBook = null;

        System.out.println("Welcome to the Library Management System!");
        System.out.println("What type of book are you adding?");
        System.out.println("1. E-Book");
        System.out.println("2. Printed Book");
        System.out.print("Enter choice (1 or 2): ");
        int bookType = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        // Get common details
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();

        System.out.print("Enter Base Price: $");
        double price = scanner.nextDouble();

        // Handle specific subclasses
        if (bookType == 1) {
            System.out.print("Enter Download Fee: $");
            double downloadFee = scanner.nextDouble();
            userBook = new EBook(title, author, price, downloadFee);
        } else if (bookType == 2) {
            System.out.print("Enter Shipping Cost: $");
            double shippingCost = scanner.nextDouble();
            userBook = new PrintedBook(title, author, price, shippingCost);
        } else {
            System.out.println("Invalid choice. Exiting...");
            scanner.close();
            return;
        }

        userBook.displayInfo();

        // Handle Overloaded Discounts
        System.out.println("\nHow would you like to apply a discount?");
        System.out.println("1. By Percentage (e.g., 10.5 for 10.5%)");
        System.out.println("2. By Fixed Amount (e.g., 5 for $5)");
        System.out.print("Enter choice (1 or 2): ");
        int discountType = scanner.nextInt();

        if (discountType == 1) {
            System.out.print("Enter percentage discount: ");
            double percentage = scanner.nextDouble();
            userBook.applyDiscount(percentage); // Triggers the double method
        } else if (discountType == 2) {
            System.out.print("Enter fixed amount discount: $");
            int fixedAmount = scanner.nextInt();
            userBook.applyDiscount(fixedAmount); // Triggers the int method
        }

        // Print final price using the overridden method
        System.out.println("Final Calculated Price: $" + String.format("%.2f", userBook.getFinalPrice()));

        scanner.close();
    }
}