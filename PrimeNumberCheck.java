import java.util.Scanner;

public class PrimeNumberCheck {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        boolean isPrime = true;

        // Use a for loop to check divisibility
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        // Use conditional statement with logical operators
        if (isPrime && number > 1) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }

        input.close();
    }
}

 

