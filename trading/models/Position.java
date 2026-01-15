package trading.models;

import java.time.LocalDateTime;

public class Position {
    private String symbol;
    private double quantity;
    private double buyPrice;
    private LocalDateTime buyDate;
    private String strategyUsed; 

    public Position(String symbol, double quantity, double buyPrice, LocalDateTime buyDate, String strategyUsed) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.buyDate = buyDate;
        this.strategyUsed = strategyUsed;
    }

    public String getSymbol() { return symbol; }
    public double getQuantity() { return quantity; }
    public LocalDateTime getBuyDate() { return buyDate; }
    public String getStrategyUsed() { return strategyUsed; }
    public double getValue(double currentPrice) { return quantity * currentPrice; }
}