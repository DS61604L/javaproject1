package projectjava1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class DanielGame2 {

    public static void main(String[] args) {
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
}
