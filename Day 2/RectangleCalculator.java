//Build a program that calculates area and perimeter of a rectangle

public class RectangleCalculator {
    public static void main(String[] args) {
        
        // Define length and width
        int length = 10;
        int width = 5;
        
        // Calculate area = length × width
        int area = length * width;
        
        // Calculate perimeter = 2 × (length + width)
        int perimeter = 2 * (length + width);
        
        // Display results
        System.out.println("Rectangle Calculator");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}

// output

// Rectangle Calculator
// Length: 10
// Width: 5
// Area: 50
// Perimeter: 30