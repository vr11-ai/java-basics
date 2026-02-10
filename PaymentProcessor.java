import java.util.Scanner;
interface PaymentMethod {
    void processPayment(double amount);
}
class CreditCardPayment implements PaymentMethod {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void processPayment(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount);
        System.out.println("Validating card: " + cardNumber);
        System.out.println("Payment Successful via Credit Card.");
    }
}

class UPIPayment implements PaymentMethod {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    public void processPayment(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
        System.out.println("Connecting to VPA: " + upiId);
        System.out.println("Payment Successful via UPI.");
    }
}

class NetBankingPayment implements PaymentMethod {
    private String bankName;

    public NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }

    public void processPayment(double amount) {
        System.out.println("Processing Net Banking payment of ₹" + amount);
        System.out.println("Redirecting to " + bankName + " secure gateway...");
        System.out.println("Payment Successful via Net Banking.");
    }
}



public class PaymentProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Checkout ---");
        System.out.print("Enter amount to pay: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); 

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card\n2. UPI\n3. Net Banking");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

        PaymentMethod payment;

        switch (choice) {
            case 1:
                System.out.print("Enter Card Number: ");
                String card = scanner.nextLine();
                payment = new CreditCardPayment(card);
                break;
            case 2:
                System.out.print("Enter UPI ID: ");
                String upi = scanner.nextLine();
                payment = new UPIPayment(upi);
                break;
            case 3:
                System.out.print("Enter Bank Name: ");
                String bank = scanner.nextLine();
                payment = new NetBankingPayment(bank);
                break;
            default:
                System.out.println("Invalid Choice. Defaulting to Cash Simulation.");
                payment = (amt) -> System.out.println("Processing Cash payment of ₹" + amt);
                break;
        }

        System.out.println("\n--- Transaction Log ---");
        payment.processPayment(amount);

        scanner.close();
    }
}