/*2. Leap Year
a. I/P -> Year, ensure it is a 4 digit number.
b. Logic -> Determine if it is a Leap Year.
c. O/P -> Print the year is a Leap Year or not.*/

import java.util.Scanner;

public class Leap_Year {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.printf("Please enter the year: ");
        int year = s.nextInt();   // input year

        // ensure it is a 4-digit number
        if (year < 1000 || year > 9999) {
            System.out.println("Invalid input");
            return;
        }

        // leap year
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is Not a Leap Year");
        }

    }
}
