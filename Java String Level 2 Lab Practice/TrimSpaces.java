//7. Write a program to trim the leading and trailing spaces from a string using the charAt() method 

import java.util.Scanner;
class StringTrimmer {
    int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;
        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    String manualSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }
        return result;
    }

    boolean compareStrings(String s1, String s2) {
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
}

public class TrimSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with leading and trailing spaces: ");
        String input = sc.nextLine();

        StringTrimmer obj = new StringTrimmer();

        int[] indexes = obj.findTrimIndexes(input);
        String manualTrim = obj.manualSubstring(input, indexes[0], indexes[1]);
        String builtInTrim = input.trim();

        boolean isSame = obj.compareStrings(manualTrim, builtInTrim);

        System.out.println("\nManual Trim Result: \"" + manualTrim + "\"");
        System.out.println("Built-in Trim Result: \"" + builtInTrim + "\"");
        System.out.println("Are both results same? " + isSame);
        sc.close();
    }
}
