/**
 * Service for running financial simulations.
 */
package com.example.financialsimulator.service;

import com.example.financialsimulator.domain.Portal;
import com.example.financialsimulator.util.ConfigLoader;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class SimulationService {
    private static final Random RANDOM = new Random();

    public void runSimulation(Portfolio portfolio, int simulationCount) {
        for (int i = 0; i < simulationCount; i++) {
            Portfolio simulationPortfolio = new Portfolio();
            for (Asset asset : portfolio.getAssets()) {
                double newValue = asset.getValue() + (RANDOM.nextGaussian() * asset.getVolatility());
                if (newValue < 0) {
                    newValue = 0; // Ensure value doesn't go negative
                }
                simulationPortfolio.addAsset(new Asset(asset.getName(), newValue, asset.getVolatility()));
            }
            // Perform additional simulation logic here
        }
    }
}
