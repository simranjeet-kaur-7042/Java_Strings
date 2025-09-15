//7. Write a program to to check if a text is palindrome and display the result

import java.util.Scanner;
class PalindromeChecker {
    boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) return true;
        if (text.charAt(start) != text.charAt(end)) return false;
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    boolean isPalindromeUsingArray(String text) {
        int len = text.length();
        char[] original = text.toCharArray();
        char[] reversed = new char[len];

        for (int i = 0; i < len; i++) {
            reversed[i] = text.charAt(len - 1 - i);
        }

        for (int i = 0; i < len; i++) {
            if (original[i] != reversed[i]) return false;
        }
        return true;
    }
}

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PalindromeChecker checker = new PalindromeChecker();

        System.out.print("Enter a text to check palindrome: ");
        String text = sc.nextLine();

        boolean resultIterative = checker.isPalindromeIterative(text);
        boolean resultRecursive = checker.isPalindromeRecursive(text, 0, text.length() - 1);
        boolean resultArray = checker.isPalindromeUsingArray(text);

        System.out.println("\nPalindrome Check Results:");
        System.out.println("Using Iterative Method: " + (resultIterative ? "Palindrome" : "Not Palindrome"));
        System.out.println("Using Recursive Method: " + (resultRecursive ? "Palindrome" : "Not Palindrome"));
        System.out.println("Using Character Array Method: " + (resultArray ? "Palindrome" : "Not Palindrome"));

        sc.close();
    }
}
