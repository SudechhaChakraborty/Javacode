//10. Java Program to Find the Largest Among Three Numbers

import java.util.Scanner;

public class LargestNumbers {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter 1st No.: a = ");
        int a = s.nextInt();
        System.out.println("Enter 2nd No.: b = ");
        int b = s.nextInt();
        System.out.println("Enter 3rd No.: c = ");
        int c = s.nextInt();

        // Find largest
        int largest;

        if (a >= b && a >= c) {
            largest = a;
        }
        else if (b >= a && b >= c) {
            largest = b;
        }
        else {
            largest = c;
        }

        System.out.println("Largest number: " + largest);
    }
}
