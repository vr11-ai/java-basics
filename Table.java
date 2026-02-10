import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        // Create scanner object
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number to see its multiplication table: ");
        int n = input.nextInt();
        
        // 1.FOR LOOP

        System.out.println("\n[For Loop Output]");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", n, i, n * i);
        }


        // 2.WHILE LOOP

        System.out.println("\n[While Loop Output]");
        int w = 1; // Initialization
        while (w <= 10) { // Condition
            System.out.println(n + " x " + w + " = " + (n * w));
            w++; // Increment
        }


        // 3.DO-WHILE LOOP

        System.out.println("\n[Do-While Loop Output]");
        int d = 1;
        do {
            System.out.println(n + " x " + d + " = " + (n * d));
            d++;
        } while (d <= 10);

        // 4.FOR-EACH LOOP 
        System.out.println("\n[For-Each Loop Output]");
        // We need an array to iterate over for this loop
        int[] multipliers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int m : multipliers) {
            System.out.println(n + " x " + m + " = " + (n * m));
        }

        input.close(); 
    }
}