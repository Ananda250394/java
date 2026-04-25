
//Create a program that takes user input and displays it

import java.util.Scanner;  // Gets the Scanner tool
public class UserInput { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Creates scanner to read input

        System.out.println("enter your age");  // Asks user for age

        int age = sc.nextInt();  // Reads the number user types

        System.out.println("your age is : " + age);  // Prints it back

        sc.close();  // Closes the scanner 
}

}