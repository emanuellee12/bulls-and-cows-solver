import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class Ex1Test {

    @Test
    void main() {
        BP_Server game = new BP_Server();
        long myID = 207881375L;
        int[] NumbersOfDigits = {2, 3, 4, 5, 6};
        int numOfDigits = NumbersOfDigits[0];
        double[] averages = new double[5];
        double average = 0;
        int round = 0;
        int SumOfRounds = 100;
        for (int PINOD = 0; PINOD < 5; PINOD += 1) {
            numOfDigits = NumbersOfDigits[PINOD];
            for (int i = 0; i < SumOfRounds; i += 1) {
                game.startGame(myID, numOfDigits);
                round = Ex1.autoEx1Game(game);
                average = average + round;
            }
            averages[PINOD] = average / SumOfRounds;
            average = 0;
        }
        System.out.println("Average required guesses 2 :"+averages[0]);
        System.out.println("Average required guesses 3 :"+averages[1]);
        System.out.println("Average required guesses 4 :"+averages[2]);
        System.out.println("Average required guesses 5 :"+averages[3]);
        System.out.println("Average required guesses 6 :"+averages[4]);

        assertEquals(12, averages[0], 2 );
        assertEquals(15, averages[1], 2 );
        assertEquals(17, averages[2], 2 );
        assertEquals(20, averages[3], 2 );
        assertEquals(24, averages[4], 2 );
    }
}

// הטסטים לא עובדים לי משום מה..
