//5.Write a program to demonstrate StringIndexOutOfBoundsException
// Hint => Define a variable of type String and take user input to assign a value
// Write a Method to generate the Exception. Access the index using charAt() beyond the length of the String. This will generate a runtime exception and abruptly stop the program.
// Write the Method to demonstrate StringIndexOutOfBoundsException. Access the index using charAt() beyond the length of the String. Then write try catch block for Exception while accessing the String method
// From the main Firstly call the method to generate the Exception then call the method to handle the RuntimeException

import java.util.Scanner;

class StringExceptionDemo {
    
    void generateException(String text) {
        System.out.println("\n--- Generating Exception ---");
        char ch = text.charAt(text.length());
        System.out.println("Character: " + ch);
    }

    void handleException(String text) {
        System.out.println("\n--- Handling Exception ---");
        try {
            char ch = text.charAt(text.length());
            System.out.println("Character: " + ch);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception Caught: " + e);
        }
    }
}

public class StringExceptionTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        StringExceptionDemo obj = new StringExceptionDemo();
        // Uncomment the next line if you want to see abrupt termination
        // obj.generateException(input);
        obj.handleException(input);

        sc.close();
    }
}
