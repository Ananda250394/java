//Write a program to determine if a year is leap year

/*Is year % 4 == 0?
    NO  → NOT LEAP YEAR
    YES → Continue

Is year % 100 == 0?
    NO  → LEAP YEAR ✓
    YES → Continue

Is year % 400 == 0?
    YES → LEAP YEAR ✓
    NO  → NOT LEAP YEAR ✗*/
    
import java.util.Scanner;

public class LeapYearBoolean {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a year: ");
        int year = input.nextInt();
        
        // Leap year logic as boolean
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        
        System.out.println(year + " is " + (isLeap ? "a LEAP YEAR" : "NOT a leap year"));
        
        input.close();
    }
}
    
    