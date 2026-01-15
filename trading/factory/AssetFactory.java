package trading.factory;

import trading.models.Asset;

public interface AssetFactory {
    Asset createAsset(String symbol, double price);
}