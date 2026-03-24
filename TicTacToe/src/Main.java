import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean gameOver = false;

        char[][] board = new char[3][3];
        for(int r = 0;r < 3;r++){
            for(int c = 0;c < 3;c++){
              board[r][c] = ' ';
            }
        }

        char player = 'X';

        while(!gameOver){
            if(print(board)){
                System.out.println("Match draw. Try again");
                return;
            }
            System.out.println("Player " + player + " move ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if(row > 2 || col > 2 || row < 0 || col < 0){
                System.out.println("Invalid Input. Try again");
                continue;
            }

            if(board[row][col] == ' '){
                board[row][col] = player;
                gameOver = wonGame(board, player);
                if(gameOver){
                    System.out.println("Player " + player + " win the game");
                }else{
                    player = player == 'X' ? '0' : 'X';
                }
            }else{
                System.out.println("Invalid move. Try again..");
            }
        }
    }

    public static boolean print(char board[][]){
        boolean draw = true;
        for(int i = 0;i < 3;i++){
            for(int j = 0;j < 3;j++){
                if(board[i][j] == ' ') draw = false;
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
        return draw;
    }

    public static boolean wonGame(char[][] board, char player){
        for(int i = 0;i < 3;i++){
            // for rows...
            if(board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            //for columns...
            if(board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }

        //for diagonals...
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;

        if(board[2][0] == player && board[1][1] == player && board[0][2] == player) return true;

        return false;
    }
}