package com.quantitymeasurement.repository;

import com.quantitymeasurement.model.QuantityMeasurementEntity;

import java.util.ArrayList;
import java.util.List;

public class QuantityMeasurementCacheRepository
        implements IQuantityMeasurementRepository {

    private final List<QuantityMeasurementEntity>
            measurements = new ArrayList<>();

    @Override
    public void save(
            QuantityMeasurementEntity entity) {

        measurements.add(entity);
    }

    @Override
    public List<QuantityMeasurementEntity>
            findAll() {

        return measurements;
    }
}