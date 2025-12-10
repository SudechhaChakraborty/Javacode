//8. Java Program to Check Whether a Number is Even or Odd

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.printf("Enter number: ");
        int n = s.nextInt();   // input number

        if (n % 2 == 0) {
            System.out.println(n + " is Even");
        } else {
            System.out.println(n + " is Odd");
        }
    }
}
