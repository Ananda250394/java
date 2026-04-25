//Create a program to reverse a number

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get number from user
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        int reversed = 0;
        int original = num;  // Store original for display
        
        // Reverse the number
        while (num != 0) {
            int digit = num % 10;        // Get last digit
            reversed = reversed * 10 + digit;  // Build reversed number
            num = num / 10;              // Remove last digit
        }
        
        // Display result
        System.out.println("Original number: " + original);
        System.out.println("Reversed number: " + reversed);
        
        input.close();
    }
}
