//Create variables of all primitive types and print their values

public class PrimitiveTypes {
    public static void main(String[] args) {
        
        // Integer types (whole numbers)
        byte myByte = 100;           // -128 to 127
        short myShort = 30000;       // -32,768 to 32,767
        int myInt = 100000;          // -2 billion to 2 billion
        long myLong = 9999999999L;   // Needs 'L' at the end
        
        // Decimal types (floating point)
        float myFloat = 5.75f;       // Needs 'f' at the end
        double myDouble = 19.99;     // Default for decimals
        
        // Character type (single character)
        char myChar = 'A';           // Uses single quotes
        
        // Boolean type (true/false)
        boolean myBoolean = true;     // true or false only
        
        // Print all values
        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("boolean: " + myBoolean);
    }
}