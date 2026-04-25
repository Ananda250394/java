//Build a program to reverse words in a sentence

import java.util.Scanner;

public class ReverseWord {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get sentence from user
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();
        
        // Split sentence into words
        String[] words = sentence.split(" ");
        
        // Reverse the order of words
        System.out.println("\nReversed sentence:");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        
        input.close();
    }
}