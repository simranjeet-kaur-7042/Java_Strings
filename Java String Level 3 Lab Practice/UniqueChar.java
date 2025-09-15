//2. Find unique characters in a string using the charAt() method and display the result

import java.util.Scanner;
class UniqueCharacters {
    int findLength(String text) {
        int count = 0;
        char[] chars = text.toCharArray();
        while (count < chars.length) {
            count++;
        }
        return count;
    }
    char[] findUnique(String text) {
        int len = findLength(text);
        char[] unique = new char[len];
        int uniqueCount = 0;
        for (int i = 0; i < len; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < uniqueCount; j++) {
                if (unique[j] == current) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                unique[uniqueCount] = current;
                uniqueCount++;
            }
        }
        char[] result = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = unique[i];
        }
        return result;
    }
}

public class UniqueChar{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UniqueCharacters obj = new UniqueCharacters();

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] uniqueChars = obj.findUnique(text);

        System.out.print("\nUnique characters in the string: ");
        for (char c : uniqueChars) {
            System.out.print(c + " ");
        }
        sc.close();
    }
}
