//4. Write a program to find the frequency of characters in a string using the charAt() method and display the result

import java.util.Scanner;
class CFrequency {
    String[][] findFrequency(String text) {
        int[] freq = new int[256]; 
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq[ch]++;
        }
        int uniqueCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            boolean alreadyCounted = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == ch) {
                    alreadyCounted = true;
                    break;
                }
            }
            if (!alreadyCounted) {
                uniqueCount++;
            }
        }

        String[][] result = new String[uniqueCount][2];
        int index = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            boolean alreadyStored = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == ch) {
                    alreadyStored = true;
                    break;
                }
            }
            if (!alreadyStored) {
                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(freq[ch]);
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
public class CharFrequency{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CFrequency obj = new CFrequency();
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] freqArray = obj.findFrequency(input);
        obj.displayFrequency(freqArray);
        sc.close();
    }
}
