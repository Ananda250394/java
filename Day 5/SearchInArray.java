//Develop a program to search for an element in an array
import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get array size
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();
        
        // Create array
        int[] arr = new int[n];
        
        // Input elements
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i+1) + ": ");
            arr[i] = input.nextInt();
        }
        
        // Get element to search
        System.out.print("\nEnter element to search: ");
        int search = input.nextInt();
        
        // Linear search
        int position = -1;  // -1 means not found
        for (int i = 0; i < n; i++) {
            if (arr[i] == search) {
                position = i;  // Found at index i
                break;  // Exit loop
            }
        }
        
        // Display result
        if (position != -1) {
            System.out.println(search + " found at position " + (position + 1));
            System.out.println("(Index: " + position + ")");
        } else {
            System.out.println(search + " not found in the array");
        }
        
        input.close();
    }
}

