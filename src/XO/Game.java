package XO;

import java.util.ArrayList;
import java.util.List;

public abstract class Game {
    protected PlayerType[][] gameBoard;
    protected PlayerType currentTurn;
    protected boolean gameOver;
    protected PlayerType winner;
    protected static final int SIZE = 5;
    protected static final int WIN_STREAK = 4;

    public Game() {
        gameBoard = new PlayerType[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                gameBoard[i][j] = PlayerType.EMPTY;
            }
        }
        currentTurn = PlayerType.X; 
        gameOver = false;
        winner = null;
    }

    public synchronized void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("| ");
            for (int j = 0; j < SIZE; j++) {
                char symbol = (gameBoard[i][j] == PlayerType.EMPTY) ? ' ' : gameBoard[i][j].name().charAt(0);
                System.out.print(symbol + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------");
    }

    public synchronized PlayerType getTurn() {
        return currentTurn;
    }

    public synchronized void setTurn(PlayerType turn) {
        this.currentTurn = turn;
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized PlayerType getWinner() {
        return winner;
    }

    public synchronized List<Cell> getFreeCells() {
        List<Cell> freeCells = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (gameBoard[i][j] == PlayerType.EMPTY) {
                    freeCells.add(new Cell(i, j));
                }
            }
        }
        return freeCells;
    }


    public synchronized boolean makeMove(int row, int col, PlayerType player) {
        if (gameOver || row < 0 || row >= SIZE || col < 0 || col >= SIZE || gameBoard[row][col] != PlayerType.EMPTY) {
            return false;
        }

        gameBoard[row][col] = player;
        printBoard();

        if (checkWin(player)) {
            gameOver = true;
            winner = player;
            System.out.println("Player " + player + " won the game!");
        } else if (getFreeCells().isEmpty()) {
            gameOver = true;
            System.out.println("Board is full");
        } else {
            // החלפת תור
            currentTurn = (currentTurn == PlayerType.X) ? PlayerType.O : PlayerType.X;
        }
        return true;
    }


    private boolean checkWin(PlayerType p) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (gameBoard[r][c] == p) {

                    if (c + WIN_STREAK <= SIZE &&
                        gameBoard[r][c+1] == p && gameBoard[r][c+2] == p && gameBoard[r][c+3] == p) return true;

                    if (r + WIN_STREAK <= SIZE &&
                        gameBoard[r+1][c] == p && gameBoard[r+2][c] == p && gameBoard[r+3][c] == p) return true;

                    if (r + WIN_STREAK <= SIZE && c + WIN_STREAK <= SIZE &&
                        gameBoard[r+1][c+1] == p && gameBoard[r+2][c+2] == p && gameBoard[r+3][c+3] == p) return true;

                    if (r + WIN_STREAK <= SIZE && c - WIN_STREAK + 1 >= 0 &&
                        gameBoard[r+1][c-1] == p && gameBoard[r+2][c-2] == p && gameBoard[r+3][c-3] == p) return true;
                }
            }
        }
        return false;
    }

    public abstract void startGame();
}