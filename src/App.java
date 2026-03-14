import java.util.Scanner;
public class App {
    static final int PLAYER1  = 1;
       static final int PLAYER2  = 2;
       static final char p1move = 'X';
       static final char p2move = 'O';
       static final int size = 3;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       System.out.print("Do you want to start the game - y/n");
        char ans = sc.next().charAt(0);
        char[][] board = initialize();
        if(ans == 'y'){
          playgame( board);
        }
        sc.close();
        
    }

    static char[][] initialize(){
        char board[][] = new char[size][size];
        for(int  i = 0;i<size;i++){
            for(int j = 0;j<size;j++){
                board[i][j] = '*';
            }
        }
    return board;
    }

    static void display(char[][] board){
        for(int i= 0;i<size;i++){
            System.out.print("\t");
            for(int j = 0;j<size;j++){
                System.out.print(board[i][j]);
                if(j<size-1){
                    System.out.print("|");
                }
            }
            System.out.println();
            if(i<size-1){
                System.out.println("\t" + "---------");
            }
        }
    }

    static boolean row_crossed(char[][] board) {
    for (int i = 0; i < size; i++) {
        if (board[i][0] == board[i][1] &&
            board[i][1] == board[i][2] &&
            board[i][0] != '*') {
            return true;
        }
    }
    return false;
}


static boolean column_crossed(char[][] board) {
    for (int i = 0; i < size; i++) {
        if (board[0][i] == board[1][i] &&
            board[1][i] == board[2][i] &&
            board[0][i] != '*') {
            return true;
        }
    }
    return false;
}

static boolean diagonal_crossed(char[][] board) {
    if (board[0][0] == board[1][1] &&
        board[1][1] == board[2][2] &&
        board[0][0] != '*') {
        return true;
    }
    if (board[0][2] == board[1][1] &&
        board[1][1] == board[2][0] &&
        board[0][2] != '*') {
        return true;
    }

    return false;
}

static boolean gameover(char[][] board){
    return row_crossed(board) || column_crossed(board) || diagonal_crossed(board);
}

static void playgame(char[][] board){
    Scanner sc = new Scanner(System.in);
    int currentPlayer = PLAYER1;

    while(true){

        display(board);

        int row, col;

        System.out.println("Player " + currentPlayer + " turn");

        System.out.print("Enter row (0-2): ");
        row = sc.nextInt();

        System.out.print("Enter column (0-2): ");
        col = sc.nextInt();

        if(board[row][col] != '*'){
            System.out.println("Cell already taken! Try again.");
            continue;
        }

        if(currentPlayer == PLAYER1){
            board[row][col] = p1move;
            currentPlayer = PLAYER2;
        } 
        else{
            board[row][col] = p2move;
            currentPlayer = PLAYER1;
        }

        if(gameover(board)){
            display(board);
            System.out.println("Game Over!");
            break;
        }
    }
sc.close();
}


}
