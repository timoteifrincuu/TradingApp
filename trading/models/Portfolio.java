package trading.models;

import java.util.ArrayList;
import java.util.List;
import trading.strategy.TradingStrategy;
import java.time.LocalDateTime;

public class Portfolio {
    private List<Position> positions = new ArrayList<>();

    public void addPosition(String symbol, double quantity, double price, String strategyName) {
        Position newPos = new Position(symbol, quantity, price, LocalDateTime.now(), strategyName);
        positions.add(newPos);
        System.out.println("Bought " + quantity + " " + symbol + " using " + strategyName);
    }

    public void sell(String symbol, TradingStrategy strategy) {
        Position toSell = null;
        for (Position p : positions) {
            if (p.getSymbol().equals(symbol)) {
                toSell = p;
                break;
            }
        }

        if (toSell != null) {
            double currentPrice = 1000.0; 
            double fee = strategy.calculateFee(toSell, LocalDateTime.now(), currentPrice);
            
            positions.remove(toSell);
            System.out.println("Sold " + symbol + ". Fee applied: $" + fee);
        } else {
            System.out.println("Cannot sell " + symbol + ". Not found in portfolio.");
        }
    }

    public void printPortfolio() {
        System.out.println("--- Current Portfolio ---");
        for (Position p : positions) {
            System.out.println(p.getSymbol() + ": " + p.getQuantity() + " units (" + p.getStrategyUsed() + ")");
        }
    }
}