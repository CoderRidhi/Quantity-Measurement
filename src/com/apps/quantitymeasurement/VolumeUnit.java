package com.apps.quantitymeasurement;

public enum VolumeUnit
        implements IMeasurable {

    LITRE(1000),
    MILLILITRE(1);

    private final double factor;

    VolumeUnit(double factor) {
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