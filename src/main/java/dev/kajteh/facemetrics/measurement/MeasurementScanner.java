package dev.kajteh.facemetrics.measurement;

import dev.kajteh.facemetrics.Gender;
import dev.kajteh.facemetrics.ScanResult;

import java.util.Collection;
import java.util.List;

public final class MeasurementScanner {

    private MeasurementScanner() {
    }

    public static <CONTEXT> ScanResult scan(
            final Collection<? extends Measurement<?, ? super CONTEXT>> measurements,
            final CONTEXT context,
            final Gender gender
    ) {
        final List<MeasurementResult<?>> results = measurements.stream()
                .<MeasurementResult<?>>map(measurement -> measure(measurement, context, gender))
                .toList();

        return new ScanResult(0, results);
    }

    private static <RESULT, CONTEXT> MeasurementResult<RESULT> measure(
            final Measurement<RESULT, ? super CONTEXT> measurement,
            final CONTEXT context,
            final Gender gender
    ) {
        final MeasurementReading<RESULT> reading = measurement.measure(context);
        return MeasurementResult.of(measurement, reading, measurement.calculateScore(gender, reading.value()));
    }
}