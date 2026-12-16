package XO;

import java.util.List;
import java.util.Scanner;

public class UserPlayer extends Player {
    private Scanner scanner;

    public UserPlayer(PlayerType type, Game game, Scanner scanner) {
        super(type, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            boolean isMyTurn = false;

            synchronized (game) {
                if (game.isGameOver()) break;
                if (game.getTurn() == this.type) {
                    List<Cell> freeCells = game.getFreeCells();
                    if (freeCells.isEmpty()) {
                        System.out.println("Board is full");
                        game.gameOver = true;
                        break;
                    }
                    isMyTurn = true;
                }
            }


            if (isMyTurn) {
                boolean validMove = false;
                while (!validMove && !game.isGameOver()) {
                    System.out.println("Your turn (" + type + "). Enter row (0-4) and column (0-4):");
                    if (scanner.hasNextInt()) {
                        int row = scanner.nextInt();
                        int col = scanner.nextInt();

                        synchronized (game) {
                            if (game.isGameOver()) break;
                            validMove = game.makeMove(row, col, this.type);
                            if (!validMove) {
                                System.out.println("Invalid or occupied cell! Try again.");
                            }
                        }
                    } else {
                        scanner.next(); 
                    }
                }
            } else {
                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}