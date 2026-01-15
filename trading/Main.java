package trading;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================");
        System.out.println("   TRADING APP   ");
        System.out.println("=================\n");

        TradingFacade app = new TradingFacade();
        app.registerUser("Timotei");
        app.loginUser("Timotei");

        System.out.println("\n--- 1. Placing Orders ---");
        app.buy("AAPL", 50, "DayTrading");
        app.buy("BTC", 1.5, "LongTerm");
        app.buy("ETH", 10, "DayTrading");

        System.out.println("\n--- 2. Viewing Portfolio ---");
        app.showPortfolio();
        app.simulateMarketChange("BTC", 31000.0);
        app.simulateMarketChange("ETH", 2100.0);

        System.out.println("\n--- 3. Selling Assets ---");
        app.sell("ETH", "DayTrading"); 
        app.showTransactionHistory();
        
        System.out.println("=====================");
        System.out.println("   END OF SESSION    ");
        System.out.println("=====================");
    }
}