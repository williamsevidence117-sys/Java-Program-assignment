import java.util.Scanner;

public class BuzzThrills {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input validation
        System.out.print("Enter an integer: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            return;
        }

        int number = input.nextInt();

        // Check for negative number
        if (number < 0) {
            System.out.println("Negative numbers are not allowed.");
        }
        // Divisible by both 3 and 5
        else if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("BuzzThrills");
        }
        // Divisible by only 3
        else if (number % 3 == 0) {
            System.out.println("Buzz");
        }
        // Divisible by only 5
        else if (number % 5 == 0) {
            System.out.println("Thrills");
        }
        // Not divisible by 3 nor 5
        else {
            System.out.println("Not divisible by 3 nor 5");
        }

        input.close();
    }
}

