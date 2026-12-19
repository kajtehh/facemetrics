package dev.kajteh.facemetrics.measurement.harmony;

import dev.kajteh.facemetrics.Gender;
import dev.kajteh.facemetrics.landmark.LandmarkContext;
import dev.kajteh.facemetrics.measurement.LandmarkMeasurement;
import dev.kajteh.facemetrics.measurement.Measurement;
import dev.kajteh.facemetrics.measurement.MeasurementRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HarmonyMeasurement extends LandmarkMeasurement<Double> {

    @NotNull MeasurementRange getIdealRange(@NotNull Gender gender);
    @NotNull MeasurementRange getToleranceRange(@NotNull Gender gender);

    @Override
    default double calculateScore(@NotNull Gender gender, @Nullable Double value) {
        final MeasurementRange ideal = getIdealRange(gender);
        final MeasurementRange tolerance = getToleranceRange(gender);

        if (value == null || !tolerance.contains(value)) {
            return 0.0;
        }

        if (ideal.contains(value)) {
            return 10.0;
        }

        final double margin = value < ideal.min()
                ? ideal.min() - tolerance.min()
                : tolerance.max() - ideal.max();

        return 10.0 * (1.0 - ideal.distanceTo(value) / margin);
    }
}
