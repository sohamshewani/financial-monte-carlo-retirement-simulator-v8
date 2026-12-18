/**
 * Unit tests for the Asset class.
 */
package com.example.financialsimulator.domain;

import org.junit.jupiter.api.Test;

public class AssetTest {
    @Test
    public void testAssetCreation() {
        Asset asset = new Asset("Apple", 100.0, 0.2);
        assert asset.getName().equals("Apple");
        assert Math.abs(asset.getValue() - 100.0) < 0.001;
        assert Math.abs(asset.getVolatility() - 0.2) < 0.001;
    }
}
