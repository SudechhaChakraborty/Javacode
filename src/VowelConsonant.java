//9. Java Program to Check Whether an Alphabet is Vowel or Consonant

import java.util.Scanner;

public class VowelConsonant {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.printf("Enter an alphabet: ");
        char ch = s.next().toLowerCase().charAt(0);  // read character

        // Check if alphabet
        if (ch < 'a' || ch > 'z') {
            System.out.println("Not an alphabet");
            return;
        }

        // Check vowel
        if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
            System.out.println(ch + " is a Vowel");
        } else {
            System.out.println(ch + " is a Consonant");
        }
    }
}
