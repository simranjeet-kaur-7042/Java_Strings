//1. Write a program to find and return the length of a string without using the length() method 

import java.util.Scanner;
class StringLengthDemo {
    int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {}
        return count;
    }
}

public class StringLength{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.next(); 
        StringLengthDemo obj = new StringLengthDemo();

        int manualLength = obj.findLength(input);

        int builtInLength = input.length();

        System.out.println("\nManual Length Calculation: " + manualLength);
        System.out.println("Built-in length() Result: " + builtInLength);

        sc.close();
    }
}
