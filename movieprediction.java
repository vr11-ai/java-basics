import java.util.Scanner;

class movieprediction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the temperature: ");
        int temp = scanner.nextInt();
        System.out.print("Enter the movie genre: ");
        String movieGenre = scanner.next(); 
        System.out.print("Is your partner ready? (true/false): ");
        boolean isPartnerReady = scanner.nextBoolean();
        System.out.print("Enter the director's name: ");
        String director = scanner.next();
if (temp>25 && movieGenre.equals("Thriller") && isPartnerReady && director.equals("Nolan")){
	System.out.println("We are going to the movie");
}
else{
	System.out.println("We are not going to the movie");
}
scanner.close();
}
}
