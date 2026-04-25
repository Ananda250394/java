//Create a program to sort an array in ascending order

import java.util.Scanner;

public class BubbleSortWithSteps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();
        
        int[] arr = new int[n];
        
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i+1) + ": ");
            arr[i] = input.nextInt();
        }
        
        System.out.println("\nOriginal array: " + arrayToString(arr));
        System.out.println("\n=== Sorting Process ===");
        
        // Bubble sort with visualization
        for (int i = 0; i < n-1; i++) {
            System.out.println("\nPass " + (i+1) + ":");
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    System.out.println("  Swapped " + arr[j+1] + " and " + arr[j] + " → " + arrayToString(arr));
                }
            }
        }
        
        System.out.println("\n=== Final Result ===");
        System.out.println("Sorted array: " + arrayToString(arr));
        
        input.close();
    }
    
    public static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        return sb.toString();
    }
}