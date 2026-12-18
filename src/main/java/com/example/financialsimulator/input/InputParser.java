/**
 * Service for parsing input CSV files.
 */
package com.example.financialsimulator.input;

import com.example.financialsimulator.domain.Asset;
import com.example.financialsimulator.domain.Portal;
import com.example.financialsimulator.util.ConfigLoader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public List<Asset> parseInput(String filePath) {
        List<Asset> assets = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0];
                    double value = Double.parseDouble(parts[1]);
                    assets.add(new Asset(name, value, 0.1)); // Volatility is a placeholder
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to parse input", e);
        }
        return assets;
    }
}
