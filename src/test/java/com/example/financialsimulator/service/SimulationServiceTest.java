/**
 * Unit tests for the SimulationService class.
 */
package com.example.financialsimulator.service;

import com.example.financialsimulator.domain.Portal;
import com.example.financialsimulator.util.ConfigLoader;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class SimulationServiceTest {
    @Test
    public void testRunSimulation() {
        SimulationService service = new SimulationService();
        List<Asset> assets = new ArrayList<>();
        assets.add(new Asset("Apple", 100.0, 0.2));
        Portfolio portfolio = new Portfolio();
        assets.forEach(portfolio::addAsset);
        service.runSimulation(portfolio, 10);
        // Assertions here
    }
}
