/*2. Sum of three Integer adds to ZERO
a. Desc -> A program with cubic running time. Read in N integers and counts the
number of triples that sum to exactly 0.
b. I/P -> N number of integer, and N integer input array
c. Logic -> Find distinct triples (i, j, k) such that a[i] + a[j] + a[k] = 0
d. O/P -> One Output is number of distinct triplets as well as the second output is to
print the distinct triplets.
*/

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;

public class three_zero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));

        // Read N
        System.out.printf("Enter N= ");
        int N = sc.nextInt();
        int[] a = new int[N];

        // Read N integers
        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
        }

        int count = 0;

        // Check all triples (i, j, k) with i < j < k
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                for (int k = j + 1; k < N; k++) {
                    if (a[i] + a[j] + a[k] == 0) {
                        out.println("Triplet: " + a[i] + " " + a[j] + " " + a[k]);
                        count++;
                    }
                }
            }
        }

        out.println("Number of distinct triplets = " + count);

        out.flush();
        sc.close();
    }
}


