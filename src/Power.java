/*3. Power of 2
a. Desc -> This program takes a command-line argument N and prints a table of the
powers of 2 that are less than or equal to 2^N.
b. I/P -> The Power Value N. Only works if 0 <= N < 31 since 2^31 overflows an int
c. Logic -> repeat until i equals N.
d. O/P -> Print the year is a Leap Year or not.*/

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.printf("Please enter a number: ");
        int N = s.nextInt();

        // check valid range
        if (N < 0 || N >= 31) {
            System.out.println("Invalid input");
            return;
        }

        int value = 1; // 2^0

        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + value);
            value = value * 2; // next power
        }

    }
}