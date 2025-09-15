//2.Write a program to create a substring from a String using the charAt() method. Also, use the String built-in method substring() to find the substring of the text. Finally Compare the the two strings and display the results.
// Hint => Take user input using the  Scanner next() method to take the String variable and also the start and the end index to get the substring from the given text
// Write a method to create a substring from a string using the charAt() method with the string, start, and end index as the parameters
// Write a method to compare two strings using the charAt() method and return a boolean result
// Use the String built-in method substring() to get the substring and compare the two strings. And finally display the result


import java.util.Scanner;
public class SubstringComparison {
    public static String manualSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end && i < text.length(); i++) {
            result += text.charAt(i);
        }
        return result;
    }
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String manualSub = manualSubstring(text, start, end);
        String builtInSub = text.substring(start, end);

        boolean comparisonResult = compareStrings(manualSub, builtInSub);

        System.out.println("\nManual Substring (using charAt): " + manualSub);
        System.out.println("Built-in Substring (substring()): " + builtInSub);
        System.out.println("Comparison Result: " + comparisonResult);
        sc.close();
    }
}
