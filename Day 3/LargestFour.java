//Write a program to determine the largest of four numbers

import java.util.Scanner;

public class LargestFour {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        int num1 = input.nextInt();
        
        System.out.print("Enter second number: ");
        int num2 = input.nextInt();
        
        System.out.print("Enter third number: ");
        int num3 = input.nextInt();
        
        System.out.print("Enter fourth number: ");
        int num4 = input.nextInt();
        
        // Compare step by step
        int largest = num1;  // Assume first is largest
        
        if (num2 > largest) {
            largest = num2;
        }
        if (num3 > largest) {
            largest = num3;
        }
        if (num4 > largest) {
            largest = num4;
        }
        
        System.out.println("\nNumbers: " + num1 + ", " + num2 + ", " + num3 + ", " + num4);
        System.out.println("Largest number is: " + largest);
        
        input.close();
    }
}
