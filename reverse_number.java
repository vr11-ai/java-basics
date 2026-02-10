import java.util.Scanner;
class reverse_number{
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
	int number = scanner.nextInt();
	int reverse = 0;
        while (number != 0) {
            int remainder = number % 10;
            reverse = reverse * 10 + remainder;
            number = number / 10;
        } 
        System.out.println("The reversed number is: " + reverse);
    }
}
	