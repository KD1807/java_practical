class ShareMarket {
    int shares = 10;

    synchronized void buyShares(String name, int quantity) {
        if (shares >= quantity) {
            System.out.println(name + " is buying " + quantity + " shares.");
            shares = shares - quantity;
            System.out.println("Shares remaining: " + shares);
        } else {
            System.out.println(name + ": Not enough shares available.");
        }
    }
}

class Buyer extends Thread {
    ShareMarket market;
    int quantity;

    Buyer(ShareMarket market, String name, int quantity) {
        super(name);
        this.market = market;
        this.quantity = quantity;
    }

    public void run() {
        market.buyShares(getName(), quantity);
    }
}

public class ShareMarketDemo {
    public static void main(String[] args) throws InterruptedException {
        ShareMarket market = new ShareMarket();

        Buyer b1 = new Buyer(market, "Buyer 1", 4);
        Buyer b2 = new Buyer(market, "Buyer 2", 5);
        Buyer b3 = new Buyer(market, "Buyer 3", 3);

        b1.start();
        b2.start();
        b3.start();

     
        b1.join();
        b2.join();
        b3.join();

        System.out.println("Final shares: " + market.shares);
    }
}
