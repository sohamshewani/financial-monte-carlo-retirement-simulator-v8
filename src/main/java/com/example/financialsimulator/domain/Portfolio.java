/**
 * Represents a financial portfolio containing assets.
 */
package com.example.financialsimulator.domain;

class Portfolio {
    private List<Asset> assets;

    public Portfolio() {
        this.assets = new ArrayList<>();
    }

    public void addAsset(Asset asset) {
        assets.add(asset);
    }

    public List<Asset> getAssets() {
        return assets;
    }
}
