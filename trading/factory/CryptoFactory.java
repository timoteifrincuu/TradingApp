package trading.factory;

import trading.models.Asset;
import trading.models.Crypto;

public class CryptoFactory implements AssetFactory {
    @Override
    public Asset createAsset(String symbol, double price) {
        return new Crypto(symbol, price);
    }
}