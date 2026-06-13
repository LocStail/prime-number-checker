import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean isPrime = true;

        System.out.print("Enter Number: ");
        int number = input.nextInt();

        if (number == 0 || number == 1) {
            isPrime = false;
            System.out.println("Invalid Input");
        }
        else {
            int numberHalf = number/2;

            for(int i = 2; i <= numberHalf; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    System.out.println("not prime");
                    break;
                }
            }
            if (isPrime) {
                System.out.println("Prime Number");
            }
        }


    }
}