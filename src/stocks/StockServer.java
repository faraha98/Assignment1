package stocks;

import java.util.Random;

public class StockServer {
    public enum Stock {
        MICROSOFT, APPLE, GOOGLE
    }

    private int microsoftValue = 215;
    private int appleValue = 180;
    private int googleValue = 300;
    private Random rand = new Random();


    public synchronized int GetStock(Stock stock) {
        switch (stock) {
            case MICROSOFT:
                return microsoftValue;
            case APPLE:
                return appleValue;
            case GOOGLE:
                return googleValue;
            default:
                throw new IllegalArgumentException("Unknown stock");
        }
    }

// 100 -500
    public synchronized void UpdateStock(Stock stock, int value) {

        int randomVal = 100 + rand.nextInt(401); 
        
        switch (stock) {
            case MICROSOFT:
                this.microsoftValue = randomVal;
                break;
            case APPLE:
                this.appleValue = randomVal;
                break;
            case GOOGLE:
                this.googleValue = randomVal;
                break;
        }
    }
}

