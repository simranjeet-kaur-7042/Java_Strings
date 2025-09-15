//4. Write a program to split the text into words and find the shortest and longest strings in a given text

import java.util.Scanner;
class WordAnalyzer {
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

    int[] findShortestAndLongest(String[][] wordLengths) {
        int n = wordLengths.length;
        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < n; i++) {
            int currentLen = Integer.valueOf(wordLengths[i][1]);
            if (currentLen < Integer.valueOf(wordLengths[shortestIndex][1])) {
                shortestIndex = i;
            }
            if (currentLen > Integer.valueOf(wordLengths[longestIndex][1])) {
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }
}

public class WordSplitMinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        WordAnalyzer obj = new WordAnalyzer();
        String[] words = obj.manualSplit(input);
        String[][] wordLengths = obj.wordWithLengths(words);
        int[] indexes = obj.findShortestAndLongest(wordLengths);

        System.out.println("\nWord\tLength");
        System.out.println("-----------------");
        for (int i = 0; i < wordLengths.length; i++) {
            System.out.println(wordLengths[i][0] + "\t" + Integer.valueOf(wordLengths[i][1]));
        }

        System.out.println("\nShortest Word: " + wordLengths[indexes[0]][0] +
                           " (Length: " + wordLengths[indexes[0]][1] + ")");
        System.out.println("Longest Word: " + wordLengths[indexes[1]][0] +
                           " (Length: " + wordLengths[indexes[1]][1] + ")");

        sc.close();
    }
}

