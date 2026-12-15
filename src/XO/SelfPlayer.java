package XO;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {
    private Random rand = new Random();

    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (game) {
                if (game.isGameOver()) {
                    break;
                }

                if (game.getTurn() == this.type) {
                    List<Cell> freeCells = game.getFreeCells();
                    if (freeCells.isEmpty()) {
                        System.out.println("Board is full");
                        game.gameOver = true;
                        break;
                    }

                    Cell chosen = freeCells.get(rand.nextInt(freeCells.size()));
                    game.makeMove(chosen.getRow(), chosen.getCol(), this.type);
                }
            }
        }
    }
}