import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int givenNumber = input.nextInt();


        int factorCount = 0;

        for (int divisor = 1; divisor <= givenNumber; divisor++) {

            if (givenNumber % divisor == 0) {
                factorCount++;
            }
        }

        if (factorCount == 2) {
            System.out.println(givenNumber + " is a prime number.");
        } else {
            System.out.println(givenNumber + " is not a prime number.");
        }


        System.out.println("\nPrime numbers between 1 and " + givenNumber + " are:");

        for (int currentNumber = 2; currentNumber <= givenNumber; currentNumber++) {

            int currentFactorCount = 0;

            for (int divisor = 1; divisor <= currentNumber; divisor++) {

                if (currentNumber % divisor == 0) {
                    currentFactorCount++;
                }
            }

            if (currentFactorCount == 2) {
                System.out.print(currentNumber + " ");
            }
        }
    }
}
