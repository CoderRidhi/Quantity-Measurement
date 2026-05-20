package com.apps.quantitymeasurement;

import java.util.Objects;

public class Length {

    private static final double EPSILON = 0.0001;

    private final double value;
    private final LengthUnit unit;

    public Length(double value, LengthUnit unit) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(
                    "Value must be finite");
        }

        if (unit == null) {
            throw new IllegalArgumentException(
                    "Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    // Convert to another unit
    public Length convertTo(LengthUnit targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        double baseValue =
                unit.convertToBaseUnit(value);

        double convertedValue =
                targetUnit.convertFromBaseUnit(baseValue);

        return new Length(
                round(convertedValue),
                targetUnit);
    }

    // Addition with explicit target unit
    public Length add(
            Length other,
            LengthUnit targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException(
                    "Other length cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        double thisBase =
                unit.convertToBaseUnit(value);

        double otherBase =
                other.unit.convertToBaseUnit(
                        other.value);

        double sumBase =
                thisBase + otherBase;

        double result =
                targetUnit.convertFromBaseUnit(
                        sumBase);

        return new Length(
                round(result),
                targetUnit);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null ||
                getClass() != obj.getClass()) {
            return false;
        }

        Length other = (Length) obj;

        double thisBase =
                unit.convertToBaseUnit(value);

        double otherBase =
                other.unit.convertToBaseUnit(
                        other.value);

        return Math.abs(
                thisBase - otherBase) < EPSILON;
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                round(unit.convertToBaseUnit(value)));
    }

    @Override
    public String toString() {

        return "Quantity("
                + value
                + ", "
                + unit
                + ")";
    }

    private double round(double value) {

        return Math.round(value * 100.0)
                / 100.0;
    }
}