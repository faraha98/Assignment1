package stocks;

import stocks.StockServer.Stock;

public class StockUpdateThread extends Thread {
    private StockServer server;

    public StockUpdateThread(StockServer server) {
        this.server = server;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {

            synchronized (server) {
                for (Stock s : Stock.values()) {
                    server.UpdateStock(s, 0);
                }
            }

            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}