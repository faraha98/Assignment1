//Toqa abu amar , 215611385

package Race;

public class Racer implements Runnable {
    private static int globalId = 1;
    private final int id;
    private int speed;
    private final Track track;

    public Racer(int speed, Track track) {
        this.id = globalId++;
        this.track = track;
        if (speed < 1 || speed > 10) {
            System.err.println("Error: speed for Runner " + id + " must be between 1 and 10. Received: " + speed);
            this.speed = 1;
        } else {
            this.speed = speed;
        }
    }

    public void go() {
        Thread.currentThread().setPriority(speed);
        for (int meter = 1; meter <= 100; meter++) {
            System.out.println("Runner " + id + " ran " + meter + " meters");
            if (meter == 100) {
                String placement = track.recordFinishAndGetPlacement();
                System.out.println("Runner " + id + " finished " + placement);
            }
        }
    }

    @Override
    public void run() {
        go();
    }
}