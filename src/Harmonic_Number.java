/*4. Harmonic Number
a. Desc -> Prints the Nth harmonic number: 1/1 + 1/2 + ... + 1/N
        (http://users.encs.concordia.ca/~chvatal/notes/harmonic.html).
                b. I/P -> The Harmonic Value N. Ensure N != 0
c. Logic -> compute 1/1 + 1/2 + 1/3 + ... + 1/N
d. O/P -> Print the Nth Harmonic Value.
*/

import java.util.Scanner;

public class Harmonic_Number {
    public static void main(String[] args) {

        System.out.printf("Harmonic Number: ");
        Scanner s = new Scanner(System.in);
        int N = s.nextInt();

        // ensure N is not zero
        if (N == 0) {
            System.out.println("Invalid input");
            return;
        }

        double harmonic = 0.0;

        for (int i = 1; i <= N; i++) {
            harmonic += 1.0 / i;
        }

        System.out.println("Harmonic value: " + harmonic);
    }
}

