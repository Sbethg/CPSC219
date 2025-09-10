//Sarah Gaiser assignment 1 Memory Game

import java.util.Scanner;

public class MemoryGame {

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        //call initializeGame to create board
        //initializeGame();
        // initialize the cards?
        //use '' for char "" for strings
        char cards[] = {'A', 'B', 'C','D','E','F','G','H'}; //how to make longer for larger grids?
        // how to add them to the board

    }//closes main method


    // change it later to allow for grid size changes min 4x4 max 10x10
    public static void initializeGame(int n) { // n will be used once I allow for grid size changes
        //To get A. Create a while loop to allow user to choose a grid size
        // if statement with restrictions: >=4, <=10,
        // else if and else to deal with errors (idk how many)
        //will have to move some of the initialized code around int board[][]

        //creates a four x four board initialize it
        //change this to: new int[n][n] later
        int[][] board = new int[4][4];

        //autofilled for me
        //loops through each row
        for (int i = 0; i < board.length; i++) {

            //autofilled for me.
            //loops through each column
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(" * "); //turns the board into show * with space on each side
            }//closes for loop

            System.out.println(); // after each row starts a new line

        }//closes for loop
    }// closes method initializeGame



    //public static void printBoard()
    // .random? is there a shuffle


    //public static void checkMatch()
    //start with an if(   ==    ) statement ??
    //else return??


    //public static void highScore()



}
