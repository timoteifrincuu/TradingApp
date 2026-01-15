package trading.command;

import trading.models.Asset;
import trading.models.User;
import java.time.LocalDateTime;

public class BuyOrder implements Order {
    private User user;
    private Asset asset;
    private double quantity;
    private String strategyName;
    private LocalDateTime timestamp;
    private double priceAtExecution;
    private boolean isExecuted = false;

    public BuyOrder(User user, Asset asset, double quantity, String strategyName) {
        this.user = user;
        this.asset = asset;
        this.quantity = quantity;
        this.strategyName = strategyName;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public void execute() {
        if (!asset.isTradable(timestamp)) {
            System.out.println("ERROR: Market is closed for " + asset.getSymbol());
            return;
        }

        this.priceAtExecution = asset.getPrice();
        user.getPortfolio().addPosition(asset.getSymbol(), quantity, priceAtExecution, strategyName);
        
        isExecuted = true;
        System.out.println("SUCCESS: Bought " + quantity + " " + asset.getSymbol() + " at $" + priceAtExecution);
    }

    @Override
    public String getOrderDetails() {
        String status = isExecuted ? "EXECUTED" : "FAILED";
        return String.format("[%s] BUY %s | Qty: %.2f | Price: $%.2f | Strat: %s | Date: %s", 
                status, asset.getSymbol(), quantity, priceAtExecution, strategyName, timestamp);
    }
}