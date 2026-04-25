//Create a program to check if a character is vowel or consonant

import java.util.Scanner;

public class VowelConsonant {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get character from user
        System.out.print("Enter a character: ");
        char ch = input.next().charAt(0);  // Read first character
        
        // Convert to lowercase for easy checking
        char lowerCh = Character.toLowerCase(ch);
        
        // Check if it's a vowel or consonant
        if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u') {
            System.out.println(ch + " is a VOWEL");
        } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println(ch + " is a CONSONANT");
        } else {
            System.out.println(ch + " is NOT a letter");
        }
        
        input.close();
    }
}