package com.apps.quantitymeasurement;

public interface IMeasurable {

    SupportsArithmetic supportsArithmetic =
            () -> true;

    double convertToBaseUnit(double value);

    double convertFromBaseUnit(double value);

    default boolean supportsArithmetic() {
        return supportsArithmetic.isSupported();
    }

    default void validateOperationSupport(
            String operation) {

        // default = supported
    }
}