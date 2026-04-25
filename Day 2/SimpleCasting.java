//Write a program demonstrating type casting (implicit and explicit)

public class SimpleCasting {
    public static void main(String[] args) {
        
        // IMPLICIT (Automatic) - Small to Large
        int a = 10;
        double b = a;  // int → double (auto)
        System.out.println("Implicit: " + a + " → " + b);
        
        // EXPLICIT (Manual) - Large to Small
        double c = 9.99;
        int d = (int) c;  // double → int (manual, loses .99)
        System.out.println("Explicit: " + c + " → " + d);
    }
}


//  output
 
// Implicit: 10 → 10.0
// Explicit: 9.99 → 9