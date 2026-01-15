package trading.singleton;

import java.util.HashMap;
import java.util.Map;
import trading.models.Asset;
import trading.factory.AssetFactory;
import trading.factory.StockFactory;
import trading.factory.CryptoFactory;

public class Market {
    private static Market instance;
    private Map<String, Asset> assets = new HashMap<>();

    private Market() {
        AssetFactory stockFactory = new StockFactory();
        AssetFactory cryptoFactory = new CryptoFactory();

        assets.put("AAPL", stockFactory.createAsset("AAPL", 150.0));
        assets.put("TSLA", stockFactory.createAsset("TSLA", 700.0));
        assets.put("BTC", cryptoFactory.createAsset("BTC", 30000.0));
        assets.put("ETH", cryptoFactory.createAsset("ETH", 2000.0));
    }

    public static Market getInstance() {
        if (instance == null) {
            instance = new Market();
        }
        return instance;
    }

    public Asset getAsset(String symbol) {
        return assets.get(symbol);
    }
    
    public boolean checkAvailability(String symbol) {
        return assets.containsKey(symbol);
    }
}