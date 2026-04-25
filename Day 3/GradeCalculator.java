//Create a grade calculator using if-else statements

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Get marks from user
        System.out.print("Enter your marks (0-100): ");
        int marks = input.nextInt();
        
        // Determine grade using if-else
        char grade;
        
        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 80) {
            grade = 'B';
        } else if (marks >= 70) {
            grade = 'C';
        } else if (marks >= 60) {
            grade = 'D';
        } else if (marks >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }
        
        // Display grade
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        
        input.close();
    }
}