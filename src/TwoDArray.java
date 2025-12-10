/*1. 2D Array
a. Desc -> A library for reading in 2D arrays of integers, doubles, or booleans from
standard input and printing them out to standard output.
        b. I/P -> M rows, N Cols, and M * N inputs for 2D Array. Use Java Scanner Class
c. Logic -> create 2 dimensional array in memory to read in M rows and N cols
d. O/P -> Print function to print 2 Dimensional Array. In Java use PrintWriter with
OutputStreamWriter to print the output to the screen.
*/

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;

public class TwoDArray{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));

        // Input M and N
        System.out.printf("Enter M= ");
        int M = sc.nextInt();
        System.out.printf("Enter N= ");
        int N = sc.nextInt();

        // Create 2D Array
        System.out.println("Enter array: ");
        int[][] arr = new int[M][N];

        // Read M x N inputs
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Print the 2D Array
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                out.print(arr[i][j] + " ");
            }
            out.println();
        }

        out.flush();
        sc.close();
    }
}
