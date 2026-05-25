
import java.util.Arrays;

/**
 * Introduction to Computer Science, Ariel University, Ex1 (manual Example + a Template for your solution)
 * See: https://docs.google.com/document/d/1C1BZmi_Qv6oRrL4T5oN9N2bBMFOHPzSI/edit?usp=sharing&ouid=113711744349547563645&rtpof=true&sd=true
 *
 * Ex1 Bulls & Cows - Automatic solution.
 * **** Add a general readme text here ****
 * Add your explanation here:
 * the plan is to find what is the game code. I created and use my solution code to find the game code.
 *
 *
 * **** General Solution (algorithm) ****
 * Add your explanation here:
 * text document : https://docs.google.com/document/d/1nqxTZ8KfRJlt5-xur96FQ6lIJY8nxaQ3YWqVwlvpPsQ/edit?usp=sharing
 *   I . At first : my question is to find which numbers are exist in the game code
 *       to answer on this question - I send a guess filled by only one number
 *       the cows be always 0 , but the bull tell us if the number is exist in the game code and how much times.
 *  II . Now my question is to find where the right numbers found in the game code.
 *       so I fill my guess with wrong number - I know the answer is B.0 C.0 .
 *       now I put one of my right numbers in the 0 index of my guess - I know if I get B.1 - the number is found
 *       in his right place. if I get C.1 - I change to the next index until I get B.1 and find the right place.
 *       now I put the right number in the right place in my Array called TARGET.
 * III . After I found all the right numbers and the right places - I can send my TARGET .
 *
 *
 * **** Results ****
 * Make sure to state the average required guesses
 * for 2,3,4,5,6 digit code:
 *
 * Average required guesses 2: ___
 * Average required guesses 3: ___
 * Average required guesses 4: ___
 * Average required guesses 5: ___
 * Average required guesses 6: ___
 *
 */
public class Ex1 {
    public static final String Title = "Ex1 demo: manual Bulls & Cows game";

    public static void main(String[] args) {
        BP_Server game = new BP_Server();            // Starting the "game-server"
        long myID = 207881375L;                      // Your ID should be written here
        int[] NumbersOfDigits = {2, 3, 4, 5, 6};     //array of all numOfDigit options
        int numOfDigits = NumbersOfDigits[0];        //Number of digits [2,6]
        double[] averages = new double[5];           //array of all average with all digits
        double average = 0;                          //the average of 100 rounds
        int round = 0;                               // the round game 1-->100
        int SumOfRounds = 1;                       //sum of rounds game = 100
        for (int PINOD = 0; PINOD < 5; PINOD+=1) {   //-PlaceInNumbersOfDigits- loop the start game with all digit options
            numOfDigits = NumbersOfDigits[PINOD];    //after 100 rounds --> the digit up by one
            for (int i = 0; i < SumOfRounds; i += 1) { //loop the game start 100 times
                game.startGame(myID, numOfDigits);   // Starting a game
                round = autoEx1Game(game);           //save the round guess and
                average = average + round;           //sum of average
            }
            averages[PINOD] = average/SumOfRounds;
            //System.out.println(Title + " with code of " + numOfDigits + " digits");
            System.out.println("* the average of " + SumOfRounds + " rounds is ---> " + average / SumOfRounds + " <--- *");
            average = 0;
        }
        System.out.println("Average required guesses 2 :"+averages[0]);
        System.out.println("Average required guesses 3 :"+averages[1]);
        System.out.println("Average required guesses 4 :"+averages[2]);
        System.out.println("Average required guesses 5 :"+averages[3]);
        System.out.println("Average required guesses 6 :"+averages[4]);
    }
//    public static void manualEx1Game(BP_Server game) {
//        Scanner sc = new Scanner(System.in);
//        int ind=1;      // Index of the guess
//        int numOfDigits = game.getNumOfDigits();
//        double max = Math.pow(10,numOfDigits);
//        while(game.isRunning()) {           // While the game is running (the code has not been found yet
//            System.out.println(ind+") enter a guess: ");
//            int g = sc.nextInt();
//            if(g>=0 && g<max) {
//                int[] guess = toArray(g, numOfDigits); // int to digit array
//                int[] res = game.play(guess); // Playing a round and getting the B,C
//                if (game.isRunning()) {     // While the game is running
//                    System.out.println(ind + ") B: " + res[0] + ",  C: " + res[1]); // Prints the Bulls [0], and the Cows [1]
//                    ind += 1;               // Increasing the index
//                }
//            }
//            else {
//                System.out.println("ERR: wrong input, try again");
//            }
//        }
//        System.out.println(game.getStatus());
//    }


    /**
     * Simple parsing function that gets an int and returns an array of digits
     * @param a - a natural number (as a guess)
     * @param size  - number of digits (to handle the 00 case).
     * @return an array of digits
     */
    private static int[] toArray(int a, int size){
        int[] c = new int[size];
        for(int j=0;j<c.length;j+=1) {
            c[j] = a%10;
            a=a/10;
        }
        return c;
    }
////////////////////////////////////////////////////
    /**
     * This function solves the Bulls & Cows game automatically.
     * You should implement
     * **** Add a specific explanation for each function ****
     *
     */

    public static int autoEx1Game(BP_Server game) {
        int size = game.getNumOfDigits();           //SIZE = Num Of Digits [2 --> 6]
        int[] guess = new int[size];                //my GUESSWORK
        int[] Numbers = new int[10];                //NUMBERS options
        int WrongNum = 0;                           //a number NOT found in the guess
        int code = 0;                               //in case the code consists of the same number like : 3333
        int[] TARGET = new int[size];               //the real code
        int RoundOfGuess = 1;                       //the guess round
        for (int i = 0; i < 10; i += 1) {           //pass of all the numbers
            Arrays.fill(guess, i);                  //fill my guess with ONE number (0 --> 9)
            int[] res = game.play(guess);           //get the result-BULL&COWS of my guess
            RoundOfGuess+=1;                              //my round is up by one
            Numbers[i] = res[0] + res[1];           //check and save how many times the number is found in the code
            if (Numbers[i] == size){                //if my guess is the real code
                code = i;                           //"code" = A number that makes up the entire code
                i = 10;                             //finish the loop
                continue;
            }
            if (res[0] == 0 ) {                     //if there is no bull --> my number NOT found in the code
                WrongNum = i;                       //my wrong number is the index
            }
        }
        Arrays.fill(TARGET, WrongNum);              //at first: fill my TARGET with wrong numbers
        for (int i = 0; i < 10; i += 1) {           //check numbers in all indexes in my numbers array
            if (Numbers[code] == size){
                i = 10;
                continue;
            }
            if (Numbers[i] == 0) {                  //if the number in the index is 0 --> the number index NOT found in the code
                continue;                           //go to the next index in the array
            }
            for(int x = 0; x<Numbers[i]; x+=1) {    //for (int x = 0; x <= Numbers[i]; x += 1) { //
                for (int j = 0; j < size; j += 1) { //Go through all the places in the code
                    if (TARGET[j] != WrongNum)      //if there is true number in my TARGET in ths index--->
                        continue;                   //---> go to the next index
                    Arrays.fill(guess, WrongNum);   //fill my guess with wrong number
                    guess[j] = i;                   //fill place j with right number
                    int[] res = game.play(guess);   //check if the right number is in his right place
                    RoundOfGuess += 1;                    //my round is up by one
                    if (res[0] == 1) {              //if the number is in his right place-->
                        TARGET[j] = i;              //fill the right place in my TARGET with the right number
                        j = size;                   //finish the loop and go to the next number 0-->9
                    }
                }
            }
        }
        game.play(TARGET);                          //send the real code
        System.out.println(game.getStatus());       //print status
        return RoundOfGuess;                        //return how much round guess were
    }
}