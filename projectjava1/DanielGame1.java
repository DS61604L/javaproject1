package projectjava1;

import java.util.Scanner;

/**
 *
 * @author pjack
 */
public class DanielGame1 {

    public static void main(String[] args) {

        System.out.println("Welcome to Game 1!");
        System.out.println("--------------------------------");
        Scanner keyboard = new Scanner(System.in);
        boolean replay = true;
        String replayAnswer; //These two lines of code determine if the game will end or replay.
        int playerCount = 0;
        int computerCount = 0; //These 3 "counts" will keep track of how many wins, loses and ties the computer and player will have.
        int tieCount = 0;

        while (replay) {

            int diceReal = (int) (Math.random() * 6 + 1); //These 2 lines of code will instruct the program to pick a number from 1 to 6.
            int diceCPU = (int) (Math.random() * 6 + 1);

            System.out.println("Player dice roll: " + diceReal);
            System.out.println("Computer dice roll: " + diceCPU);
            //These next few if statements are determining what to update and output depending on the dice results.
            if (diceCPU > diceReal) {
                System.out.println("You Lost! Computer Wins!");
                computerCount++;
            } else if (diceCPU < diceReal) {
                System.out.println("You Win! Computer Lost!");
                playerCount++;
            } else if (diceCPU == diceReal) {
                System.out.println("You and the Computer tied!");
                tieCount++;
            }

            System.out.println("----------------------------");
            System.out.println("Player Wins: " + playerCount);
            System.out.println("Computer Wins: " + computerCount);
            System.out.println("Total Ties: " + tieCount);

            System.out.println("----------------------------");
            System.out.println("Play Again? (Y/N)"); //If the player wants to play again the program will update the 'replay' boolean begin again.
            replayAnswer = keyboard.nextLine();

            if (replayAnswer.equals("Y")) {
                replay = true;
            } else {
                replay = false;
            }
        }

    }
}
