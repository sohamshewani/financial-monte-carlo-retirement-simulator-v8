/**
 * Service for generating reports from simulation results.
 */
package com.example.financialsimulator.reporting;

import com.example.financialsimulator.domain.Portal;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class ReportingService {
    public void generateReport(Portfolio portfolio, String outputPath) {
        try (FileWriter writer = new FileWriter(outputPath)) {
            writer.write("Name,Value\n");
            for (Asset asset : portfolio.getAssets()) {
                writer.write(asset.getName() + "," + asset.getValue() + "\n");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate report", e);
        }
    }
}
