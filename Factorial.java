import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = input.nextInt();

        // 1. FOR LOOP
        long factFor = 1;
        for (int i = 1; i <= n; i++) {
            factFor *= i;
        }
        System.out.println("For Loop: " + n + "! = " + factFor);

        // 2. WHILE LOOP
        long factWhile = 1;
        int j = 1;
        while (j <= n) {
            factWhile *= j;
            j++;
        }
        System.out.println("While Loop: " + n + "! = " + factWhile);

        // 3. DO-WHILE LOOP
        long factDo = 1;
        int k = 1;
        if (n >= 0) { // Safety check for do-while
            do {
                if(n == 0) break; 
                factDo *= k;
                k++;
            } while (k <= n);
        }
        System.out.println("Do-While Loop: " + n + "! = " + factDo);

        // 4. FOR-EACH LOOP
        // We create an array of size n to iterate through
        long factForEach = 1;
        int[] numbers = new int[n];
        for (int m = 0; m < n; m++) numbers[m] = m + 1; 

        for (int num : numbers) {
            factForEach *= num;
        }
        System.out.println("For-Each Loop: " + n + "! = " + factForEach);

        input.close();
    }
}