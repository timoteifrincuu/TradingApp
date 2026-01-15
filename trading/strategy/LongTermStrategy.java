package trading.strategy;

import trading.models.Position;
import java.time.LocalDateTime;

public class LongTermStrategy implements TradingStrategy {

    @Override
    public String getStrategyName() {
        return "LongTerm";
    }

    @Override
    public double calculateFee(Position position, LocalDateTime sellDate, double currentPrice) {
        System.out.println("[Strategy] Long Term investment sold. Standard logic.");
        return 0.0; 
    }
}