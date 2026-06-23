package com.apps.quantitymeasurement;

public enum WeightUnit
        implements IMeasurable {

    GRAM(1),
    KILOGRAM(1000);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    @Override
    public double convertToBaseUnit(
            double value) {

        return value * factor;
    }

    @Override
    public double convertFromBaseUnit(
            double value) {

        return value / factor;
    }
}