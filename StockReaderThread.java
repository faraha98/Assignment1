package stocks;

import java.util.Random;
import stocks.StockServer.Stock;

public class StockReaderThread extends Thread {
    private String personName;
    private StockServer server;
    private Stock stockToWatch;

    public StockReaderThread(String personName, StockServer server, Stock stockToWatch) {
        this.personName = personName;
        this.server = server;
        this.stockToWatch = stockToWatch;
    }

    private String formatStockName(Stock stock) {
        String name = stock.name().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    @Override
    public void run() {
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            int stockValue = server.GetStock(stockToWatch);
            System.out.println("Name: " + personName + ", " + formatStockName(stockToWatch) + " Stock: " + stockValue + " USD");

            try {

                int sleepTime = 1000 + rand.nextInt(2001);
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}