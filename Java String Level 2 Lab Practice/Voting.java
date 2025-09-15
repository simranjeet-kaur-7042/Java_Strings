//8. Write a program to take user input for the age of all 10 students in a class and check whether the student can vote depending on his/her age is greater or equal to 18.

import java.util.Random;
import java.util.Scanner;
class VotingEligibility {
    int[] generateAges(int n) {
        Random rand = new Random();
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = 10 + rand.nextInt(90); 
        }
        return ages;
    }

    String[][] checkEligibility(int[] ages) {
        int n = ages.length;
        String[][] result = new String[n][2];

        for (int i = 0; i < n; i++) {
            result[i][0] = String.valueOf(ages[i]);
            if (ages[i] < 0) {
                result[i][1] = "false"; 
            } else if (ages[i] >= 18) {
                result[i][1] = "true";  
            } else {
                result[i][1] = "false"; 
            }
        }
        return result;
    }

    void displayTable(String[][] data) {
        System.out.println("\nAge\tCan Vote?");
        System.out.println("-------------------");
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + "\t" + data[i][1]);
        }
    }
}

public class Voting{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        VotingEligibility obj = new VotingEligibility();

        int[] ages = obj.generateAges(n);
        String[][] results = obj.checkEligibility(ages);
        obj.displayTable(results);
        sc.close();
    }
}
