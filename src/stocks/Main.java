package stocks;

import stocks.StockServer.Stock;

public class Main {
    
    public static void main(String[] args) {
        StockServer server = new StockServer();

        StockReaderThread tami = new StockReaderThread("Tami Tan", server, Stock.MICROSOFT);
        StockReaderThread tim = new StockReaderThread("Tim Seruli", server, Stock.APPLE);
        StockReaderThread sima = new StockReaderThread("Sima Didas", server, Stock.GOOGLE);

        StockUpdateThread updater = new StockUpdateThread(server);

        tami.start();
        tim.start();
        sima.start();
        updater.start();
    }
}