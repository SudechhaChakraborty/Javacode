/*
3. Write a program Distance.java that takes two integer command-line arguments x
and y and prints the Euclidean distance from the point (x, y) to the origin
*/

import java.util.Scanner;

public class Distance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x: ");
        int x = sc.nextInt();

        System.out.print("Enter value of y: ");
        int y = sc.nextInt();

        double distance = Math.sqrt(x*x + y*y);

        System.out.println("Distance from (" + x + ", " + y + ") to origin = " + distance);
    }
}
