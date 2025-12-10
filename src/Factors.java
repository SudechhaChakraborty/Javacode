/*5. Factors
a. Desc -> Computes the prime factorization of N using brute force.
b. I/P -> Number to find the prime factors
c. Logic -> Traverse till i*i <= N instead of i <= N for efficiency.
d. O/P -> Print the prime factors of number N.
*/

import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {

        System.out.print("Enter a number: ");
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();

        if (N <= 1) {
            System.out.println("No prime factors");
            return;
        }

        System.out.println("Prime factors of " + N + ":");

        // Check for factors from 2 to sqrt(N)
        for (int i = 2; i * i <= N; i++) {
            while (N % i == 0) {
                System.out.println(i);
                N /= i;    // reduce N
            }
        }

        // If remaining N is > 1, it is prime
        if (N > 1) {
            System.out.println(N);
        }
    }
}
