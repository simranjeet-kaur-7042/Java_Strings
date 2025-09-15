//5. Write a program to find the frequency of characters in a string using unique characters and display the result

import java.util.Scanner;
class CFrequencyUnique {
    char[] uniqueCharacters(String text) {
        int len = text.length();
        char[] uniqueTemp = new char[len];
        int uniqueCount = 0;

        for (int i = 0; i < len; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                uniqueTemp[uniqueCount] = current;
                uniqueCount++;
            }
        }

        char[] uniqueChars = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = uniqueTemp[i];
        }
        return uniqueChars;
    }

    String[][] findFrequency(String text) {
        int[] freq = new int[256]; 
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq[ch]++;
        }

        char[] uniqueChars = uniqueCharacters(text);
        String[][] result = new String[uniqueChars.length][2];

        for (int i = 0; i < uniqueChars.length; i++) {
            result[i][0] = String.valueOf(uniqueChars[i]);
            result[i][1] = String.valueOf(freq[uniqueChars[i]]);
        }

        return result;
    }
    void displayFrequency(String[][] freqArray) {
        System.out.println("\nCharacter\tFrequency");
        System.out.println("------------------------");
        for (int i = 0; i < freqArray.length; i++) {
            System.out.println(freqArray[i][0] + "\t\t" + freqArray[i][1]);
        }
    }
}
public class CharFrequencyUnique{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CFrequencyUnique obj = new CFrequencyUnique();

        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String[][] freqArray = obj.findFrequency(input);
        obj.displayFrequency(freqArray);
        sc.close();
    }
}
