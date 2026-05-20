package com.apps.quantitymeasurement;

public class Length {

    private static final double EPSILON = 0.0001;

    private final double value;
    private final LengthUnit unit;

    public enum LengthUnit {

        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double toBaseUnit(double value) {
            return value * conversionFactor;
        }

        public double fromBaseUnit(double baseValue) {
            return baseValue / conversionFactor;
        }
    }

    public Length(double value, LengthUnit unit) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(
                    "Length value must be finite");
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

    public Length convertTo(LengthUnit targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        double baseValue =
                unit.toBaseUnit(value);

        double convertedValue =
                targetUnit.fromBaseUnit(baseValue);

        return new Length(
                convertedValue,
                targetUnit);
    }

    
    public Length add(Length other) {

        if (other == null) {
            throw new IllegalArgumentException(
                    "Other length cannot be null");
        }

        double thisBase =
                this.unit.toBaseUnit(this.value);

        double otherBase =
                other.unit.toBaseUnit(other.value);

        double sumBase =
                thisBase + otherBase;

        double resultValue =
                this.unit.fromBaseUnit(sumBase);

        return new Length(
                resultValue,
                this.unit);
    }

    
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
                this.unit.toBaseUnit(this.value);

        double otherBase =
                other.unit.toBaseUnit(other.value);

        double sumBase =
                thisBase + otherBase;

        double resultValue =
                targetUnit.fromBaseUnit(sumBase);

        return new Length(
                resultValue,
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
                this.unit.toBaseUnit(this.value);

        double otherBase =
                other.unit.toBaseUnit(other.value);

        return Math.abs(
                thisBase - otherBase) < EPSILON;
    }

    @Override
    public String toString() {

        return "Quantity(" +
                value +
                ", " +
                unit +
                ")";
    }
}