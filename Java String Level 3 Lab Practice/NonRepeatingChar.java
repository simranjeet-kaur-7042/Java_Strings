//3. Write a program to find the first non-repeating character in a string and show the result


import java.util.Scanner;
class FirstNonRepeatingChar {
    char findFirstNonRepeating(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq[ch]++;
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (freq[ch] == 1) {
                return ch;
            }
        }
        return '\0'; 
    }
}

public class NonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FirstNonRepeatingChar obj = new FirstNonRepeatingChar();

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        char firstUnique = obj.findFirstNonRepeating(input);

        if (firstUnique != '\0') {
            System.out.println("The first non-repeating character is: " + firstUnique);
        } else {
            System.out.println("No non-repeating character found.");
        }

        sc.close();
    }
}
