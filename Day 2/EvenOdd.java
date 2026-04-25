//Develop a program to check if a number is even or odd

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get number from user
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        // Check if even or odd using modulus operator (%)
        if (num % 2 == 0) {
            System.out.println(num + " is EVEN");
        } else {
            System.out.println(num + " is ODD");
        }
        
        input.close();
    }
}