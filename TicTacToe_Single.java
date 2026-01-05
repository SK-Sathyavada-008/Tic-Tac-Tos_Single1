package Projects;
import java.util.Scanner;
import java.util.InputMismatchException; 
import java.util.Random;

public class TicTacToe_Single {

    static String[][] board; 
    static boolean win = false; 
    
    public static void grid() {
        System.out.println("---------------");
        for(int i=0; i<3; i++) {
            System.out.print("|");
            for(int j=0; j<3; j++) {
                System.out.print(" " + board[i][j] + " | ");
            }
            System.out.println("\n---------------");
        }
    }
    
    public static boolean winCheck(String xo) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(xo) && board[i][1].equals(xo) && board[i][2].equals(xo)) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (board[0][j].equals(xo) && board[1][j].equals(xo) && board[2][j].equals(xo)) {
                return true;
            }
        }
        if (board[0][0].equals(xo) && board[1][1].equals(xo) && board[2][2].equals(xo)) {
            return true;
        }
        if (board[0][2].equals(xo) && board[1][1].equals(xo) && board[2][0].equals(xo)) {
            return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        board = new String[3][3];
        int k = 1;     
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                board[i][j] = Integer.toString(k);
                k++;
            }
        }
        System.out.println("---------------------");
        System.out.println("⚔️ TIC - TAC - TOE ⚔️");
        System.out.println("---------------------");
        System.out.println();
        System.out.println("Can you defeat the program?🤔");
        System.out.println();
        grid();
        
        for(int i=0; i<9; i++) {
            try {
                if(i % 2 == 0) {
                    // User (X) Logic
                    System.out.print("\nEnter number to place X: ");
                    int nx = sc.nextInt();
                    
                    if(nx < 1 || nx > 9) {
                        System.out.println("Invalid slot! Please enter 1-9.");
                        i--; continue;
                    }
                    int row = (nx - 1) / 3;
                    int col = (nx - 1) % 3;

                    if(!board[row][col].equals("X") && !board[row][col].equals("O")) {
                        board[row][col] = "X";
                    } else {
                        System.out.println("Place already occupied");
                        i--;
                        continue;
                    }
                    
                    grid();
                    win = winCheck("X");
                    if(win) {
                        System.out.println("\nX Wins!");
                        break;
                    }
                } else {
                    // Computer O Logic
                    int row, col, random;
                    while (true) {
                        random = rand.nextInt(9) + 1; 
                        row = (random - 1) / 3;
                        col = (random - 1) % 3;
                        
                        if (!board[row][col].equals("X") && !board[row][col].equals("O")) {
                            board[row][col] = "O";
                            System.out.println("\nComputer placed O at: " + random);
                            break;
                        }
                    }
                    
                    grid();
                    win = winCheck("O");
                    if(win) {
                        System.out.println("\nO (Computer) Wins!");
                        break;
                    }
                }
                
                if (i == 8 && !win) {
                    System.out.println("\nIt's a Draw!");
                }
            }
            catch(InputMismatchException e) {
                System.out.println("Error: Please enter numbers only (1-9)!");
                sc.next(); 
                i--;      
            }
        }
        sc.close();
    }
}