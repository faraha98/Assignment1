//Toqa abu amar , 215611385

package Race;

public class Track {
    private int finishedRacers = 0;

    public synchronized String recordFinishAndGetPlacement() {
        finishedRacers++;
        switch (finishedRacers) {
            case 1:
                return "1st";
            case 2:
                return "2nd";
            case 3:
                return "3rd";
            default:
                return finishedRacers + "th";
        }
    }
}