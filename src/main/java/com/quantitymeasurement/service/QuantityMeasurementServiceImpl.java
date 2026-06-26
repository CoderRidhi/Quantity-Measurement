package com.quantitymeasurement.service;

import com.quantitymeasurement.model.QuantityDTO;
import com.quantitymeasurement.model.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.IQuantityMeasurementRepository;

import java.util.ArrayList;
import java.util.List;

public class QuantityMeasurementServiceImpl
        implements IQuantityMeasurementService {

    private final IQuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(
            IQuantityMeasurementRepository repository) {

        this.repository = repository;
    }

    @Override
    public boolean compareQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        boolean result =
                first.getValue() == second.getValue()
                && first.getUnit().equalsIgnoreCase(
                        second.getUnit());

        repository.save(
                new QuantityMeasurementEntity(
                        System.currentTimeMillis(),
                        "COMPARE",
                        first.toString(),
                        second.toString(),
                        String.valueOf(result)));

        return result;
    }

    @Override
    public QuantityDTO addQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        double result =
                first.getValue() + second.getValue();

        QuantityDTO quantity =
                new QuantityDTO(
                        result,
                        first.getUnit());

        repository.save(
                new QuantityMeasurementEntity(
                        System.currentTimeMillis(),
                        "ADD",
                        first.toString(),
                        second.toString(),
                        quantity.toString()));

        return quantity;
    }

    @Override
    public QuantityDTO subtractQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        double result =
                first.getValue() - second.getValue();

        QuantityDTO quantity =
                new QuantityDTO(
                        result,
                        first.getUnit());

        repository.save(
                new QuantityMeasurementEntity(
                        System.currentTimeMillis(),
                        "SUBTRACT",
                        first.toString(),
                        second.toString(),
                        quantity.toString()));

        return quantity;
    }

    @Override
    public QuantityDTO divideQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        if (second.getValue() == 0) {
            throw new ArithmeticException(
                    "Cannot divide by zero");
        }

        double result =
                first.getValue() / second.getValue();

        QuantityDTO quantity =
                new QuantityDTO(
                        result,
                        first.getUnit());

        repository.save(
                new QuantityMeasurementEntity(
                        System.currentTimeMillis(),
                        "DIVIDE",
                        first.toString(),
                        second.toString(),
                        quantity.toString()));

        return quantity;
    }

    @Override
    public QuantityDTO convertQuantity(
            QuantityDTO quantity,
            String targetUnit) {

        QuantityDTO converted =
                new QuantityDTO(
                        quantity.getValue(),
                        targetUnit);

        repository.save(
                new QuantityMeasurementEntity(
                        System.currentTimeMillis(),
                        "CONVERT",
                        quantity.toString(),
                        targetUnit,
                        converted.toString()));

        return converted;
    }

    @Override
    public List<String> getMeasurementHistory() {

        List<String> history =
                new ArrayList<>();

        for (QuantityMeasurementEntity entity
                : repository.findAll()) {

            history.add(entity.toString());
        }

        return history;
    }
}