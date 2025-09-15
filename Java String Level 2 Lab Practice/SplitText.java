//2. Write a program to split the text into words, compare the result with the split() method and display the result 

import java.util.Scanner;
class SplitTextDemo {
    int findLength(String text) {
        int count = 0;
        while (true) {
            if (count >= text.toCharArray().length) {
                break;
            }
            count++;
        }
        return count;
    }

    String[] manualSplit(String text) {
        int len = findLength(text);
        int spaceCount = 0;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                spaceCount++;
            }
        }
        int wordCount = spaceCount + 1;
        String[] words = new String[wordCount];
        int wordIndex = 0;
        String currentWord = "";
        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                currentWord += ch;
            } else {
                words[wordIndex++] = currentWord;
                currentWord = "";
            }
        }
        words[wordIndex] = currentWord;
        return words;
    }

    boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }
}
public class SplitText{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        SplitTextDemo obj = new SplitTextDemo();
        String[] manualWords = obj.manualSplit(input);
        String[] builtInWords = input.split(" ");
        boolean isSame = obj.compareArrays(manualWords, builtInWords);

        System.out.println("\nManual Split Result:");
        for (String word : manualWords) {
            System.out.println(word);
        }

        System.out.println("\nBuilt-in Split Result:");
        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("\nAre both results same? " + isSame);
        sc.close();
    }
}
