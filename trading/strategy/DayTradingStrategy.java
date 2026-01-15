package trading.strategy;

import trading.models.Position;
import java.time.LocalDateTime;

public class DayTradingStrategy implements TradingStrategy {
    
    @Override
    public String getStrategyName() {
        return "DayTrading";
    }

    @Override
    public double calculateFee(Position position, LocalDateTime sellDate, double currentPrice) {
        boolean sameDay = position.getBuyDate().toLocalDate().isEqual(sellDate.toLocalDate());
        
        if (sameDay) {
            System.out.println("[Strategy] Day Trading success. No extra fee.");
            return 0.0;
        } else {
            double value = position.getQuantity() * currentPrice;
            double fee = value * 0.05; 
            System.out.println("[Strategy] Day Trading failed! Held overnight. Penalty fee: $" + fee);
            return fee;
        }
    }
}