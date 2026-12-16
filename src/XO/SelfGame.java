package XO;

public class SelfGame extends Game {
    private Player p1;
    private Player p2;

    public SelfGame() {
        super();
        p1 = new SelfPlayer(PlayerType.X, this);
        p2 = new SelfPlayer(PlayerType.O, this);
    }

    @Override
    public void startGame() {
        System.out.println("Starting SelfGame (AI vs AI)...");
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