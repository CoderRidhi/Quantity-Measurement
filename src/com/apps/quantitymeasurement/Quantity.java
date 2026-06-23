package com.apps.quantitymeasurement;

import java.util.Objects;

public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid quantity value");
        }

        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    // =========================
    // CONVERT TO TARGET UNIT
    // =========================

    public Quantity<U> convertTo(U targetUnit) {

        double baseValue =
                unit.convertToBaseUnit(value);

        double convertedValue =
                targetUnit.convertFromBaseUnit(baseValue);

        convertedValue =
                Math.round(convertedValue * 100.0) / 100.0;

        return new Quantity<>(convertedValue, targetUnit);
    }

    // =========================
    // ADDITION
    // =========================

    public Quantity<U> add(Quantity<U> other) {

        return add(other, this.unit);
    }

    public Quantity<U> add(
            Quantity<U> other,
            U targetUnit) {

        double thisBase =
                this.unit.convertToBaseUnit(this.value);

        double otherBase =
                other.unit.convertToBaseUnit(other.value);

        double totalBase =
                thisBase + otherBase;

        double result =
                targetUnit.convertFromBaseUnit(totalBase);

        result =
                Math.round(result * 100.0) / 100.0;

        return new Quantity<>(result, targetUnit);
    }

    // =========================
// SUBTRACTION
// =========================

public Quantity<U> subtract(Quantity<U> other) {

    return subtract(other, this.unit);
}

public Quantity<U> subtract(
        Quantity<U> other,
        U targetUnit) {

    if (other == null) {
        throw new IllegalArgumentException("Quantity cannot be null");
    }

    if (targetUnit == null) {
        throw new IllegalArgumentException("Target unit cannot be null");
    }

    double thisBase =
            this.unit.convertToBaseUnit(this.value);

    double otherBase =
            other.unit.convertToBaseUnit(other.value);

    double resultBase =
            thisBase - otherBase;

    double result =
            targetUnit.convertFromBaseUnit(resultBase);

    result =
            Math.round(result * 100.0) / 100.0;

    return new Quantity<>(result, targetUnit);
}

// =========================
// DIVISION
// =========================

public double divide(Quantity<U> other) {

    if (other == null) {
        throw new IllegalArgumentException("Quantity cannot be null");
    }

    double thisBase =
            this.unit.convertToBaseUnit(this.value);

    double otherBase =
            other.unit.convertToBaseUnit(other.value);

    if (otherBase == 0) {
        throw new ArithmeticException("Division by zero");
    }

    return thisBase / otherBase;
}
    // =========================
    // EQUALITY
    // =========================

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null ||
                getClass() != obj.getClass()) {
            return false;
        }

        Quantity<?> other =
                (Quantity<?>) obj;

        // Cross-category prevention
        if (this.unit.getClass() !=
                other.unit.getClass()) {

            return false;
        }

        double thisBase =
                this.unit.convertToBaseUnit(this.value);

        double otherBase =
                other.unit.convertToBaseUnit(other.value);

        return Double.compare(thisBase, otherBase) == 0;
    }

    @Override
    public int hashCode() {

        double baseValue =
                unit.convertToBaseUnit(value);

        return Objects.hash(baseValue, unit.getClass());
    }

    @Override
    public String toString() {

        return "Quantity(" +
                value +
                ", " +
                unit.getUnitName() +
                ")";
    }
}