package projectjava1;

import java.util.Random;
import java.util.Scanner;

public class DanielGame3 {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Random rand = new Random();
        int playerCard1 = rand.nextInt(10) + 1; //These first two int lines of code will pick a number between 1 and 10 and set them as the two number to play between.
        int playerCard2 = rand.nextInt(10) + 1;
        int playerCard3 = rand.nextInt(10) + 1;
        int dealerCard1 = rand.nextInt(10) + 1; //These next two int lines will be for the dealer and decides their hand.
        int dealerCard2 = rand.nextInt(10) + 1;
        int playerBalance = 10; //This line determines how much the player has to bet with.
        int playerCardTotal = playerCard1 + playerCard2; //these next two lines will help to determine the total of player and dealer, and if one has won.
        int dealerCardTotal = dealerCard1 + dealerCard2;
        //int minBet =1;
        //int maxBet = 10;
        int betAmount;
        String betAnswer;
        String cardChoice;

        System.out.println("Welcome to Game 3!");
        System.out.println("~Blackjack~");
        System.out.println("Player Balance: " + playerBalance);
        System.out.println("Would you like to see the rules? (Y/N)"); //When the player is asked if they want to bet, the variable 'i' is initializied and depending on their answer, it is given different values.
        String rules = keyboard.nextLine();                           //If the value the player enters isn't a correct one, the while loop will ask again until given a correct answering, breaking the loop.    
        int x = 0;
        if (rules.equals("Y") || rules.equals("y") || rules.equals("N") || rules.equals("n")) {
            x = 1;
        }

        while (x != 1) {
            rules = keyboard.nextLine();
            if (rules.equals("Y") || rules.equals("y") || rules.equals("N") || rules.equals("n")) {
                x = 1;
            } else {
                System.out.println("Please enter a valid input. (Y/N)");
            }
        }

        if (rules.equals("Y") || rules.equals("y")) {
            System.out.println("In Blackjack, the goal is to have a hand that is higher than the dealers,");
            System.out.println("but doesn't exceed 21.");
            System.out.println("If you total higher than 21, you lose.");
            System.out.println("You will begin playing with 10 chips.");
            System.out.println(" ");
        }

        System.out.println("Would you like to bet?");
        betAnswer = keyboard.nextLine();
        int i = 0;
        if (betAnswer.equals("Y") || betAnswer.equals("y") || betAnswer.equals("N") || betAnswer.equals("n")) {
            i = 1;
        }

        while (i != 1) {
            betAnswer = keyboard.nextLine();
            if (betAnswer.equals("Y") || betAnswer.equals("y") || betAnswer.equals("N") || betAnswer.equals("n")) {
                i = 1;
            } else {
                System.out.println("Please enter a valid input. (Y/N)");
            }
        }

        if (i == 2) {
            System.out.println("End of game."); //If the player doesnt want to bet, the game ends.
            System.out.println("------------------------------");
        }
        System.out.println("How much would you like to bet?");
        betAmount = keyboard.nextInt();
        keyboard.nextLine(); // This command is added to clear the buffer and allow input on the "cardChoice" variable.

        while (betAmount < 1 || betAmount > 10) {
            System.out.println("Please enter a valid amount to bet.");
            betAmount = keyboard.nextInt();
        }

        if (betAmount > playerBalance) {
            System.out.println("You input a value greater than your own balance.");
        }

        System.out.println(" ");
        System.out.println("Your first card: " + playerCard1);
        System.out.println("Your second card: " + playerCard2);
        System.out.println("Card Total is : " + playerCardTotal);
        System.out.println("Do you want another card?:");
        cardChoice = keyboard.nextLine();
        if (cardChoice.equals("Y") || cardChoice.equals("y")) {
            System.out.println("Your third card is: " + playerCard3);
            playerCardTotal = playerCardTotal + playerCard3;
            System.out.println("Your new total is: " + playerCardTotal);
        }

        System.out.println(" ");
        System.out.println("Dealer's first card: " + dealerCard1);
        System.out.println("Dealer's second card: " + dealerCard2);
        System.out.println("Card total of: " + dealerCardTotal);

        if (playerCardTotal < dealerCardTotal && (dealerCardTotal < 21)) {
            System.out.println("You went bust! You lose your bet.");
            playerBalance = playerBalance - betAmount;
        }
        if (playerCardTotal == 21) {
            System.out.println("You got Blackjack! You win!");
        }
        if (playerCardTotal > dealerCardTotal && (playerCardTotal < 21)) {
            betAmount = betAmount * 2;
            playerBalance = playerBalance + betAmount;
            System.out.println("You win! Your bet amount has been doubled.");
        }

        System.out.println("Player Balance: " + playerBalance);
        System.out.println("----------------------------");
    }
}
