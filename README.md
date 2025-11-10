# To run the application
Run DiceRollerApplication class as Java Application

# Initial Source obtained from Microsoft Co-pilot
## Query:
There is a game that is played with 5 dice. The objective of the game is to obtain the lowest possible score. To that end, the rules of the game are as follows: All dice are thrown on a board.
If there are any 3’s, all the 3’s are taken off the board and a score of 0 is awarded for this roll.
If there are not any 3’s, the lowest die is taken off the board and the value of that lowest die is awarded for this roll.
The remaining dice are now re-thrown and the same procedure as above is followed until there are no dice left on the board.
The total score for the game is the sum of all the rolls. write it in Java

## Original Code from Co-pilot
import java.util.*;

public class LowestScoreDiceGame {
    private static final int NUM_DICE = 5;
    private static final int DIE_SIDES = 6;
    private static final Random random = new Random();

    public static void main(String[] args) {
        int totalScore = playGame();
        System.out.println("Total score: " + totalScore);
    }

    public static int playGame() {
        List<Integer> dice = new ArrayList<>();
        for (int i = 0; i < NUM_DICE; i++) {
            dice.add(rollDie());
        }

        int totalScore = 0;

        while (!dice.isEmpty()) {
            System.out.println("Rolled dice: " + dice);
            if (dice.contains(3)) {
                dice.removeIf(die -> die == 3);
                System.out.println("Removed all 3s. Score for this roll: 0");
            } else {
                int min = Collections.min(dice);
                dice.remove(Integer.valueOf(min));
                totalScore += min;
                System.out.println("Removed lowest die (" + min + "). Score for this roll: " + min);
            }

            // Re-roll remaining dice
            List<Integer> newRoll = new ArrayList<>();
            for (int i = 0; i < dice.size(); i++) {
                newRoll.add(rollDie());
            }
            dice = newRoll;
        }

        return totalScore;
    }

    private static int rollDie() {
        return random.nextInt(DIE_SIDES) + 1;
    }
}