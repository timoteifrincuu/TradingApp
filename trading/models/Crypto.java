package trading.models;

import java.time.LocalDateTime;

public class Crypto extends Asset {
    public Crypto(String symbol, double price) {
        super(symbol, price);
    }

    @Override
    public boolean isTradable(LocalDateTime transactionTime) {
        return true; 
    }
}