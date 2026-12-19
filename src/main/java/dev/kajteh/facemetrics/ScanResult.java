package dev.kajteh.facemetrics;

import dev.kajteh.facemetrics.measurement.Measurement;
import dev.kajteh.facemetrics.measurement.MeasurementResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record ScanResult(double totalScore, List<MeasurementResult<?>> results) {

    @SuppressWarnings("unchecked")
    public <TYPE> @Nullable MeasurementResult<TYPE> get(final Measurement<TYPE, ?> measurement) {
        return this.results.stream()
                .filter(result -> result.id().equals(measurement.id()))
                .map(result -> (MeasurementResult<TYPE>) result)
                .findFirst()
                .orElse(null);
    }
}