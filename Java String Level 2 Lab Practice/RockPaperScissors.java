//9. Rock-Paper-Scissors is a game played between a minimum of two players. Each player can choose either rock, paper, or scissors. Here the game is played between a user and a computer. Based on the rules, either a player or a computer will win. Show the stats of player and computer win in a tabular format across multiple games. Also, show the winning percentage between the player and the computer.

import java.util.Scanner;
class RockPaperScissorsGame {
    String getComputerChoice() {
        int choice = (int) (Math.random() * 3); 
        if (choice == 0) return "rock";
        else if (choice == 1) return "paper";
        else return "scissors";
    }

    String findWinner(String user, String comp) {
        if (user.equals(comp)) {
            return "Draw";
        }
        if ((user.equals("rock") && comp.equals("scissors")) ||
            (user.equals("paper") && comp.equals("rock")) ||
            (user.equals("scissors") && comp.equals("paper"))) {
            return "Player";
        } else {
            return "Computer";
        }
    }

    String[][] calculateStats(int playerWins, int computerWins, int totalGames) {
        String[][] stats = new String[2][3];
        stats[0][0] = "Player";
        stats[0][1] = String.valueOf(playerWins);
        stats[0][2] = String.format("%.2f", (playerWins * 100.0) / totalGames);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f", (computerWins * 100.0) / totalGames);

        return stats;
    }

    void displayResults(String[][] games, String[][] stats) {
        System.out.println("\nGame Results:");
        System.out.println("Game\tPlayer\tComputer\tWinner");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" + games[i][0] + "\t" + games[i][1] + "\t\t" + games[i][2]);
        }

        System.out.println("\nWin Statistics:");
        System.out.println("Player\tWins\tPercentage");
        System.out.println("----------------------------");
        for (int i = 0; i < stats.length; i++) {
            System.out.println(stats[i][0] + "\t" + stats[i][1] + "\t" + stats[i][2] + "%");
        }
    }
}

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RockPaperScissorsGame obj = new RockPaperScissorsGame();

        System.out.print("Enter number of games: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        String[][] games = new String[n][3];
        int playerWins = 0, computerWins = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter your choice (rock/paper/scissors): ");
            String playerChoice = sc.nextLine().toLowerCase();
            String computerChoice = obj.getComputerChoice();
            String winner = obj.findWinner(playerChoice, computerChoice);

            if (winner.equals("Player")) playerWins++;
            else if (winner.equals("Computer")) computerWins++;

            games[i][0] = playerChoice;
            games[i][1] = computerChoice;
            games[i][2] = winner;
        }

        String[][] stats = obj.calculateStats(playerWins, computerWins, n);
        obj.displayResults(games, stats);
        sc.close();
    }
}
