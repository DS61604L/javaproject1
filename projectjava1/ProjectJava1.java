package project1;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ProjectJava1 {

    public static void main(String[] args) {

    Scanner keyboard = new Scanner(System.in);

        //go to game 1
        //go to game 2
        //go to game 3 
        //exit application
        boolean isRunning = true;

        while (isRunning) {
            
            printMenu();

            int userInput = keyboard.nextInt();

            switch (userInput) {
                case 1: //this is the 'else if' statement
                    game1();
                    break;
                case 2:
                    game2();
                    break;
                case 3:
                    game3();
                    break;
                case 0:
                    exit();
                    isRunning = false;
                    break;
                default: //this is the 'else' statement
                    System.out.println("Invalid input, try again.");
                    break;
            }

        }

    }
        static void printMenu() { //this is a function to help wrap code together
            System.out.println("-----------------------------------");
            System.out.println("Please select an option: ");
            System.out.println("    1. Game 1");
            System.out.println("    2. Game 2");
            System.out.println("    3. Game 3");
            System.out.println("    0. Exit");
            System.out.print("     : ");
        }
        
        static void game1() {
            System.out.println("Game 1");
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
        
        static void game2() {
            System.out.println("Game 2");
            Scanner keyboard = new Scanner(System.in);
        Random rand = new Random();
        int cardNumber1 = rand.nextInt(13) + 1; //These first two int lines of code will pick a number between 1 and 13 and set them as the two number to play between.
        int cardNumber2 = rand.nextInt(13) + 1;
        int cardNumber3 = rand.nextInt(13) + 1; //This line will be the outcome and determine whether the player has won or lost.
        int playerBalance = 10; //This line determines how much the player has to bet with.
        int betAmount;
        boolean cardBetween;
        List<Integer> diff = new ArrayList<Integer>(); // This will intialize an array for numbers between the first two card values to be added to.
        String betAnswer;

        System.out.println("Welcome to Game 2!");
        System.out.println("~Acey Deucey~");
        System.out.println("Player Balance: " + playerBalance);
        System.out.println("Would you like to see the rules? (Y/N)");
        String rules = keyboard.nextLine();

        if (rules.equals("Y") || rules.equals("y")) {
            System.out.println("In Acey Deucey, the Dealer will present you with two cards.");
            System.out.println("Based on the two cards numbers, you will decide whether you want the dealer to pick up a third card or not.");
            System.out.println("If you do pick a third card and its number is between the two previous card numbers, you win.");
            System.out.println("You will begin playing with 10 chips.");
            System.out.println(" ");
        }

        switch (cardNumber1) {
            case 11:
                // If one of the cards drawn is a face card, their name is printed along with their numerical value.
                System.out.println("First card is: Jack (" + cardNumber1 + ")");
                break;
            case 12:
                System.out.println("First card is: Queen (" + cardNumber1 + ")");
                break;
            case 13:
                System.out.println("First card is: King (" + cardNumber1 + ")");
                break;
            default:
                System.out.println("First card is: " + cardNumber1);
                break;
        }

        switch (cardNumber2) {
            case 11:
                System.out.println("Second card is: Jack (" + cardNumber2 + ")");
                break;
            case 12:
                System.out.println("Second card is: Queen (" + cardNumber2 + ")");
                break;
            case 13:
                System.out.println("Second card is: King (" + cardNumber2 + ")");
                break;
            default:
                System.out.println("Second card is: " + cardNumber2);
                break;
        }

        if (cardNumber1 == cardNumber2) {
            System.out.println("2 of the same, Tie!");
            System.out.println("----------------------------");
        } else {
            System.out.println("Would you like to bet?");
            betAnswer = keyboard.nextLine();

            if (betAnswer.equals("Y") || betAnswer.equals("y")) {
                System.out.println("How much would you like to bet?");
                betAmount = keyboard.nextInt();

                if (betAmount > playerBalance) {
                    System.out.println("You input a value greater than your own balance.");
                } else {
                    System.out.println("The final card is: " + cardNumber3);

                    if (cardNumber1 > cardNumber2) { // For loops are initialized that add the values between the two card numbers to the 'diff' array. 
                        for (int i = cardNumber2 + 1; i < cardNumber1; i++) { // 'i' is initialized in the loop as a number greater than the value of the smaller card.
                            diff.add(i); // For each loop, the value of 'i' is increased by 1 and added to the 'diff' array, until it reaches 1 value smaller than the greater card.
                        }
                    } else if (cardNumber2 > cardNumber1) {
                        for (int i = cardNumber1 + 1; i < cardNumber2; i++) {
                            diff.add(i);
                        }
                    }

                    cardBetween = diff.contains(cardNumber3); // This boolean will return True if the the value of the third card is between the values of the first two cards.
                    if (cardBetween) { // If the value of the third card is between the values of the first two, the player wins the round and their bet amount is doubled and added to player balance.
                        betAmount = betAmount * 2;
                        playerBalance = playerBalance + betAmount;
                        System.out.println("You won the round and your total bet has been doubled and added to balance.");
                    } else if (!cardBetween) { // If the value of the third card is not between the values of the first two, the player loses the round and their bet amount is decreased.
                        playerBalance = playerBalance - betAmount;
                        System.out.println("You lost the round and lost some chips.");
                    }
                }
                System.out.println("Player Balance: " + playerBalance);

                System.out.println("----------------------------");
            }
        }
        }
        
        static void game3() {
            System.out.println("Game 3");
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
        
        static void exit() {
            System.out.println("Exit");
        }
    
    }
    
