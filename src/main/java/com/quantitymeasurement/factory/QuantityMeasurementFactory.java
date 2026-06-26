package com.quantitymeasurement.factory;

import com.quantitymeasurement.controller.QuantityMeasurementController;
import com.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.quantitymeasurement.service.IQuantityMeasurementService;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;

public class QuantityMeasurementFactory {

    private QuantityMeasurementFactory() {
    }

    public static QuantityMeasurementController
            createController() {

        IQuantityMeasurementRepository repository =
                new QuantityMeasurementCacheRepository();

        IQuantityMeasurementService service =
                new QuantityMeasurementServiceImpl(
                        repository);

        return new QuantityMeasurementController(
                service);
    }
}