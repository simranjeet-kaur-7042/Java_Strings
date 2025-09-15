//9. Write a program to convert the complete text to uppercase and compare the results


import java.util.Scanner;

class UpperCaseDemo {
    String convertToUpper(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32); 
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

public class UpperCaseTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter some text: ");
        String input = sc.nextLine();

        UpperCaseDemo obj = new UpperCaseDemo();
        String manualUpper = obj.convertToUpper(input);
        String builtInUpper = input.toUpperCase();
        boolean isSame = obj.compareStrings(manualUpper, builtInUpper);

        System.out.println("\nManual Uppercase Conversion: " + manualUpper);
        System.out.println("Built-in toUpperCase Result: " + builtInUpper);
        System.out.println("Are both results same? " + isSame);

        sc.close();
    }
}
