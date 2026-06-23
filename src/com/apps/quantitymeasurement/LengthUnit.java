package com.apps.quantitymeasurement;

public enum LengthUnit
        implements IMeasurable {

    FEET(12),
    INCHES(1),
    YARD(36);

    private final double factor;

    LengthUnit(double factor) {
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