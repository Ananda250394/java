//Write a program to check if a number is prime

import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get number from user
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        boolean isPrime = true;
        
        // Check for numbers less than 2
        if (num <= 1) {
            isPrime = false;
        } else {
            // Check divisibility from 2 to num-1
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;  // No need to check further
                }
            }
        }
        
        // Display result
        if (isPrime) {
            System.out.println(num + " is a PRIME number");
        } else {
            System.out.println(num + " is NOT a prime number");
        }
        
        input.close();
    }
}

