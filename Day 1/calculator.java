//Develop a simple calculator for two numbers (addition only)

import java.util.Scanner;  // Import Scanner tool

public class calculator { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create Scanner object
        System.out.println("Enter The numbers : ");
        int a = sc.nextInt();  // Read first number
        int b = sc.nextInt();  // Read second number
        
        int c = a + b;  // Add them

        int d = a - b;
        
        System.out.println("Addition of the number is: " + c);
        System.out.println("subraction of the number is: " + d);
        
        sc.close();  // Close scanner
    } 
}
