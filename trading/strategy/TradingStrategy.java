package trading.strategy;

import trading.models.Position;
import java.time.LocalDateTime;

public interface TradingStrategy {
    double calculateFee(Position position, LocalDateTime sellDate, double currentPrice);
    String getStrategyName();
}