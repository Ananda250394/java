//Create a program to check if a string is palindrome

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get string from user
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        
        // Check if palindrome
        boolean isPalindrome = true;
        
        // Compare characters from start and end
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        
        // Display result
        if (isPalindrome) {
            System.out.println("\"" + str + "\" is a PALINDROME");
        } else {
            System.out.println("\"" + str + "\" is NOT a palindrome");
        }
        
        input.close();
    }
}