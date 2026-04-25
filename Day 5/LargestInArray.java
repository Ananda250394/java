//Write a program to find the largest element in an array

import java.util.Scanner;

public class LargestInArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Step 1: Create array
        int[] numbers = {25, 42, 18, 37, 19, 50, 12};
        
        // Step 2: Assume first element is largest
        int largest = numbers[0];
        
        // Step 3: Compare with all other elements
        for(int i = 1; i < numbers.length; i++) {
            if(numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        
        // Step 4: Display result
        System.out.print("Array elements: ");
        for(int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\nLargest element is: " + largest);
    }
}