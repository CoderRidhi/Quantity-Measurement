package com.quantitymeasurement.service;

import com.quantitymeasurement.model.QuantityDTO;

import java.util.List;

public interface IQuantityMeasurementService {

    boolean compareQuantities(
            QuantityDTO first,
            QuantityDTO second);

    QuantityDTO addQuantities(
            QuantityDTO first,
            QuantityDTO second);

    QuantityDTO subtractQuantities(
            QuantityDTO first,
            QuantityDTO second);

    QuantityDTO divideQuantities(
            QuantityDTO first,
            QuantityDTO second);

    QuantityDTO convertQuantity(
            QuantityDTO quantity,
            String targetUnit);

    List<String> getMeasurementHistory();
}