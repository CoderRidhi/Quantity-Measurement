package com.quantitymeasurement.controller;

import com.quantitymeasurement.model.QuantityDTO;
import com.quantitymeasurement.service.IQuantityMeasurementService;

import java.util.List;

public class QuantityMeasurementController {

    private final IQuantityMeasurementService service;

    public QuantityMeasurementController(
            IQuantityMeasurementService service) {

        this.service = service;
    }

    public boolean compareQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        return service.compareQuantities(
                first,
                second);
    }

    public QuantityDTO addQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        return service.addQuantities(
                first,
                second);
    }

    public QuantityDTO subtractQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        return service.subtractQuantities(
                first,
                second);
    }

    public QuantityDTO divideQuantities(
            QuantityDTO first,
            QuantityDTO second) {

        return service.divideQuantities(
                first,
                second);
    }

    public QuantityDTO convertQuantity(
            QuantityDTO quantity,
            String targetUnit) {

        return service.convertQuantity(
                quantity,
                targetUnit);
    }

    public List<String> getMeasurementHistory() {

        return service.getMeasurementHistory();
    }
}