

public class TicTacToe {

    static String [] board = {" ", " ", " ", " ", " ", " ", " ", " ", " "};
    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe!");
        // Making Moves
        makeMove(board, "X", 0);
        makeMove(board, "O", 2);
        makeMove(board, "X", 4);
        makeMove(board, "O", 6);
        makeMove(board, "X", 8);
        displayBoard(board);
}
    
    //Moves Logic
public static void makeMove(String [] board, String move, int position) {
        if (move == "X" || move == "x") {
            board[position] = move;
        } else if (move == "O" || move == "o") {
            board[position] = move;
        } else {
            System.out.println("You must enter a valid X or O value to play");
        }
    }
    //Display results logic
    public static void displayBoard(String [] board) {
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
    }

}