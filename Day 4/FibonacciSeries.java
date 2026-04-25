//Create a program to print Fibonacci series

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get number of terms
        System.out.print("Enter number of terms: ");
        int n = input.nextInt();
        
        System.out.println("\nFibonacci Series (first " + n + " terms):");
        
        // First two terms
        int first = 0, second = 1;
        
        // Print series
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            
            // Calculate next term
            int next = first + second;
            first = second;
            second = next;
        }
        
        input.close();
    }
}