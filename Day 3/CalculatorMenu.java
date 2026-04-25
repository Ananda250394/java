//Build a simple menu-driven program using switch-case

import java.util.Scanner;

public class CalculatorMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        int a, b;
        
        do {
            System.out.println("\n=== CALCULATOR MENU ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            choice = input.nextInt();
            
            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                a = input.nextInt();
                System.out.print("Enter second number: ");
                b = input.nextInt();
                
                switch(choice) {
                    case 1:
                        System.out.println("Result: " + a + " + " + b + " = " + (a + b));
                        break;
                    case 2:
                        System.out.println("Result: " + a + " - " + b + " = " + (a - b));
                        break;
                    case 3:
                        System.out.println("Result: " + a + " × " + b + " = " + (a * b));
                        break;
                    case 4:
                        if (b != 0) {
                            System.out.println("Result: " + a + " ÷ " + b + " = " + (a / b));
                        } else {
                            System.out.println("Error! Cannot divide by zero");
                        }
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Thank you for using calculator!");
            } else {
                System.out.println("Invalid choice! Please enter 1-5");
            }
            
        } while(choice != 5);
        
        input.close();
    }
}