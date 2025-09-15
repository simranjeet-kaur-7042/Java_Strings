//6. Write a program to find the frequency of characters in a string using nested loops and display the result

import java.util.Scanner;
class CFrequencyNested {
    String[][] findFrequency(String text) {
        char[] chars = text.toCharArray();
        int len = chars.length;
        int[] freq = new int[len];

        for (int i = 0; i < len; i++) {
            freq[i] = 1;
        }
        for (int i = 0; i < len; i++) {
            if (chars[i] == '0') continue;
            for (int j = i + 1; j < len; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }
        int uniqueCount = 0;
        for (int i = 0; i < len; i++) {
            if (chars[i] != '0') {
                uniqueCount++;
            }
        }
        String[][] result = new String[uniqueCount][2];
        int index = 0;
        for (int i = 0; i < len; i++) {
            if (chars[i] != '0') {
                result[index][0] = String.valueOf(chars[i]);
                result[index][1] = String.valueOf(freq[i]);
                index++;
            }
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
public class CharFrequencyNested{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CFrequencyNested obj = new CFrequencyNested();
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String[][] freqArray = obj.findFrequency(input);
        obj.displayFrequency(freqArray);
        sc.close();
    }
}
