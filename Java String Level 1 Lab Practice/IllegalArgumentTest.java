//6. Write a program to demonstrate IllegalArgumentException
// Hint => Define a variable of type String and take user input to assign a value
// Write a Method to generate the Exception. Here use the subString() and set the start index to be greater than the end index. This will generate a runtime exception and abruptly stop the program. 
// Write the Method to demonstrate IllegalArgumentException. Here use the subString() and set the start index to be greater than the end index. This will generate a runtime exception. Use the try-catch block to handle the IllegalArgumentException and the generic runtime exception
// From the main Firstly call the method to generate the Exception then call the method to handle the RuntimeException

import java.util.Scanner;
class IllegalArgumentDemo {

    void generateException(String text) {
        System.out.println("\n--- Generating Exception ---");
        String sub = text.substring(5, 2); 
        System.out.println("Substring: " + sub);
    }

    void handleException(String text) {
        System.out.println("\n--- Handling Exception ---");
        try {
            String sub = text.substring(5, 2);
            System.out.println("Substring: " + sub);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e);
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }
}

public class IllegalArgumentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        IllegalArgumentDemo obj = new IllegalArgumentDemo();

        // This will crash the program
        // obj.generateException(input);
        obj.handleException(input);

        sc.close();
    }
}

