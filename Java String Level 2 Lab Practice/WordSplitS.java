//3. Write a program to split the text into words and return the words along with their lengths in a 2D array

import java.util.Scanner;
class WordSplitDemo {
    int findLength(String text) {
        int count = 0;
        char[] chars = text.toCharArray();
        while (count < chars.length) {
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

    String[][] wordWithLengths(String[] words) {
        int n = words.length;
        String[][] result = new String[n][2];

        for (int i = 0; i < n; i++) {
            int wordLen = findLength(words[i]);
            result[i][0] = words[i];
            result[i][1] = String.valueOf(wordLen);
        }
        return result;
    }
}

public class WordSplitS{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        WordSplitDemo obj = new WordSplitDemo();
        String[] words = obj.manualSplit(input);
        String[][] wordLengths = obj.wordWithLengths(words);

        System.out.println("\nWord\tLength");
        System.out.println("-----------------");
        for (int i = 0; i < wordLengths.length; i++) {
            System.out.println(wordLengths[i][0] + "\t" + Integer.valueOf(wordLengths[i][1]));
        }

        sc.close();
    }
}
