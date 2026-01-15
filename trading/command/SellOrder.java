package trading.command;

import trading.models.User;
import trading.models.Asset;
import trading.strategy.TradingStrategy;
import java.time.LocalDateTime;

public class SellOrder implements Order {
    private User user;
    private Asset asset;
    private TradingStrategy strategyLogic; 
    private LocalDateTime timestamp;

    public SellOrder(User user, Asset asset, TradingStrategy strategyLogic) {
        this.user = user;
        this.asset = asset;
        this.strategyLogic = strategyLogic;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public void execute() {
        user.getPortfolio().sell(asset.getSymbol(), strategyLogic);
    }

    @Override
    public String getOrderDetails() {
        return String.format("[EXECUTED] SELL %s | Date: %s", asset.getSymbol(), timestamp);
    }
}