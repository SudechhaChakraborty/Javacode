//6. Java Program to Compute Quotient and Remainder

import java.util.Scanner;

public class Quotient_Remainder {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.printf("Enter dividend: ");
        int dividend = s.nextInt();   // number to be divided
        System.out.printf("Enter divisor: ");
        int divisor = s.nextInt();    // number dividing

        if (divisor == 0) {
            System.out.println("Division by zero not allowed");
            return;
        }

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;

        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);
    }
}
