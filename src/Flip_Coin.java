/* 1. Flip Coin and print percentage of Heads and Tails
a. I/P -> The number of times to Flip Coin. Ensure it is a positive integer.
b. Logic -> Use Random Function to get value between 0 and 1. If < 0.5 then tails or
heads
c. O/P -> Percentage of Head vs Tails*/


import java.util.Scanner;
public class Flip_Coin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("No. of times to flip the coin: ");
        int n = sc.nextInt(); // number of flips

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int heads = 0;
        int tails = 0;

        for (int i = 0; i < n; i++) {
            double rand = Math.random(); // random value between 0 and 1

            if (rand < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }

        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;

        //System.out.println("No. of times to flip the coin: " + n);

        System.out.println("Heads: " + headPercent + "%");
        System.out.println("Tails: " + tailPercent + "%");

        sc.close();

    }
}
