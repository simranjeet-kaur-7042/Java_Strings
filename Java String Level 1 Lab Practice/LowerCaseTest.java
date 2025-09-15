//10. Write a program to convert the complete text to lowercase and compare the results

import java.util.Scanner;
class LowerCaseDemo {
    String convertToLower(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32); 
            }
            result += ch;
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

public class LowerCaseTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter some text: ");
        String input = sc.nextLine();

        LowerCaseDemo obj = new LowerCaseDemo();
        String manualLower = obj.convertToLower(input);
        String builtInLower = input.toLowerCase();
        boolean isSame = obj.compareStrings(manualLower, builtInLower);

        System.out.println("\nManual Lowercase Conversion: " + manualLower);
        System.out.println("Built-in toLowerCase Result: " + builtInLower);
        System.out.println("Are both results same? " + isSame);

        sc.close();
    }
}

