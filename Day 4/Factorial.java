//Find factorial of a number using different loop types

import java.util.Scanner;

public class Factorial{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        // Check for negative numbers
        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers!");
        } else {
            // Method 1: Using FOR loop
            System.out.println("\n=== Using FOR Loop ===");
            factorialFor(num);
            
            // Method 2: Using WHILE loop
            System.out.println("\n=== Using WHILE Loop ===");
            factorialWhile(num);
            
            // Method 3: Using DO-WHILE loop
            System.out.println("\n=== Using DO-WHILE Loop ===");
            factorialDoWhile(num);
        }
        
        input.close();
    }
    
    // Factorial using FOR loop
    public static void factorialFor(int n) {
        long factorial = 1;  // Using long to handle large results
        
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        
        System.out.println("Factorial of " + n + " = " + factorial);
    }
    
    // Factorial using WHILE loop
    public static void factorialWhile(int n) {
        long factorial = 1;
        int i = 1;
        
        while (i <= n) {
            factorial *= i;  // Same as: factorial = factorial * i
            i++;
        }
        
        System.out.println("Factorial of " + n + " = " + factorial);
    }
    
    // Factorial using DO-WHILE loop
    public static void factorialDoWhile(int n) {
        long factorial = 1;
        int i = 1;
        
        // Special case: factorial of 0 is 1
        if (n == 0) {
            System.out.println("Factorial of 0 = 1");
            return;
        }
        
        do {
            factorial *= i;
            i++;
        } while (i <= n);
        
        System.out.println("Factorial of " + n + " = " + factorial);
    }
}