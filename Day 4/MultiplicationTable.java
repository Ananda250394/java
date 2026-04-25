//Print multiplication table for a given number

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get number from user
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        // Print multiplication table (1 to 10)
        System.out.println("\nMultiplication Table of " + num + ":");
        System.out.println("=========================");
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " × " + i + " = " + (num * i));
        }
        
        input.close();
    }
}