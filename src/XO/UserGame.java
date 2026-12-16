package XO;

import java.util.Scanner;

public class UserGame extends Game {
    private Player p1;
    private Player p2;

    public UserGame(Scanner scanner) {
        super();
        p1 = new UserPlayer(PlayerType.X, this, scanner);
        p2 = new SelfPlayer(PlayerType.O, this);
    }

    @Override
    public void startGame() {
        System.out.println("Starting UserGame (User [X] vs AI [O])...");
        printBoard();
        p1.start();
        p2.start();
        try {
            p1.join();
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}