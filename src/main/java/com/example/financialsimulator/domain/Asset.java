/**
 * Represents an asset in the financial portfolio.
 */
package com.example.financialsimulator.domain;

class Asset {
    private String name;
    private double value;
    private double volatility;

    public Asset(String name, double value, double volatility) {
        this.name = name;
        this.value = value;
        this.volatility = volatility;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    public double getVolatility() {
        return volatility;
    }
}
