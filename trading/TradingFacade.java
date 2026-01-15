package trading;

import trading.command.Broker;
import trading.command.BuyOrder;
import trading.command.Order;
import trading.command.SellOrder;
import trading.models.Asset;
import trading.models.User;
import trading.singleton.Market;
import trading.singleton.UserManager;
import trading.strategy.DayTradingStrategy;
import trading.strategy.LongTermStrategy;
import trading.strategy.TradingStrategy;

public class TradingFacade {
    private Market market;
    private UserManager userManager;
    private Broker broker;
    private User currentUser;

    public TradingFacade() {
        this.market = Market.getInstance();
        this.userManager = UserManager.getInstance();
        this.broker = new Broker();
    }

    public void registerUser(String name) {
        userManager.register(name);
    }

    public void loginUser(String name) {
        userManager.login(name);
        this.currentUser = userManager.getCurrentUser();
    }

    public void buy(String symbol, double quantity, String strategyName) {
        if (currentUser == null) {
            System.out.println("Please login first!");
            return;
        }

        Asset asset = market.getAsset(symbol);
        if (asset == null) {
            System.out.println("Asset " + symbol + " does not exist.");
            return;
        }

        Order order = new BuyOrder(currentUser, asset, quantity, strategyName);
        broker.placeOrder(order);
        asset.addObserver(currentUser);
    }

    public void sell(String symbol, String strategyType) {
        if (currentUser == null) return;

        Asset asset = market.getAsset(symbol);
        
        TradingStrategy strategy;
        if (strategyType.equalsIgnoreCase("DayTrading")) {
            strategy = new DayTradingStrategy();
        } else {
            strategy = new LongTermStrategy();
        }

        Order order = new SellOrder(currentUser, asset, strategy);
        broker.placeOrder(order);
    }

    public void showPortfolio() {
        if (currentUser != null) {
            currentUser.getPortfolio().printPortfolio();
        }
    }

    public void showTransactionHistory() {
        broker.showHistory();
    }

    public void simulateMarketChange(String symbol, double newPrice) {
        Asset asset = market.getAsset(symbol);
        if (asset != null) {
            System.out.println("\n>>> MARKET FLASH: " + symbol + " moving to $" + newPrice);
            asset.setPrice(newPrice);
        }
    }
}