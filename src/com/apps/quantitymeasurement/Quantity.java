package com.apps.quantitymeasurement;

import java.util.Objects;

public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    private void validate(Quantity<U> other) {
        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
    }

    private Quantity<U> performOperation(
            Quantity<U> other,
            ArithmeticOperation operation,
            U resultUnit) {

        validate(other);

        unit.validateOperationSupport(
        operation.name());

        double firstValue =
                unit.convertToBaseUnit(value);

        double secondValue =
                other.unit.convertToBaseUnit(other.value);

        double resultBaseValue;

        switch (operation) {

            case ADD:
                resultBaseValue =
                        firstValue + secondValue;
                break;

            case SUBTRACT:
                resultBaseValue =
                        firstValue - secondValue;
                break;

            case DIVIDE:
                if (secondValue == 0) {
                    throw new ArithmeticException(
                            "Cannot divide by zero");
                }

                resultBaseValue =
                        firstValue / secondValue;
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported operation");
        }

        double convertedResult =
                resultUnit.convertFromBaseUnit(
                        resultBaseValue);

        return new Quantity<>(
                convertedResult,
                resultUnit);
    }

    public Quantity<U> add(
            Quantity<U> other) {

        return performOperation(
                other,
                ArithmeticOperation.ADD,
                unit);
    }

    public Quantity<U> add(
        Quantity<U> other,
        U targetUnit) {

    validate(other);

    double firstValue =
            unit.convertToBaseUnit(value);

    double secondValue =
            other.unit.convertToBaseUnit(
                    other.value);

    double resultBase =
            firstValue + secondValue;

    double result =
            targetUnit.convertFromBaseUnit(
                    resultBase);

    return new Quantity<>(
            result,
            targetUnit);
}
    public Quantity<U> subtract(
            Quantity<U> other) {

        return performOperation(
                other,
                ArithmeticOperation.SUBTRACT,
                unit);
    }

    public Quantity<U> divide(
            Quantity<U> other) {

        return performOperation(
                other,
                ArithmeticOperation.DIVIDE,
                unit);
    }

    public Quantity<U> convertTo(
        U targetUnit) {

    double baseValue =
            unit.convertToBaseUnit(
                    value);

    double converted =
            targetUnit
                    .convertFromBaseUnit(
                            baseValue);

    return new Quantity<>(
            converted,
            targetUnit);
    }

    @Override
    public boolean equals(Object obj) {


        if (this == obj)
            return true;

        if (!(obj instanceof Quantity<?>))
            return false;

        Quantity<?> other =
                (Quantity<?>) obj;

        if (other.unit.getClass()!= unit.getClass()) 
        {
            return false;
        }

        double thisBase =
                unit.convertToBaseUnit(value);

        double otherBase =
                ((IMeasurable) other.unit)
                        .convertToBaseUnit(
                                other.value);

        return Math.abs(
                thisBase - otherBase)
                < 0.0001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                unit.convertToBaseUnit(value));
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }

    
}