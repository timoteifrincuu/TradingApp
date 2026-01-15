package trading.factory;

import trading.models.Asset;
import trading.models.Stock;

public class StockFactory implements AssetFactory {
    @Override
    public Asset createAsset(String symbol, double price) {
        return new Stock(symbol, price);
    }
}