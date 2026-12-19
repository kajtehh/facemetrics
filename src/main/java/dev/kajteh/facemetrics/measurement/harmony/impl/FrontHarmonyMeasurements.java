package dev.kajteh.facemetrics.measurement.harmony.impl;

import dev.kajteh.facemetrics.Gender;
import dev.kajteh.facemetrics.landmark.Landmark;
import dev.kajteh.facemetrics.landmark.LandmarkContext;
import dev.kajteh.facemetrics.measurement.MeasurementRange;
import dev.kajteh.facemetrics.measurement.MeasurementReading;
import dev.kajteh.facemetrics.measurement.harmony.HarmonyMeasurement;
import org.jetbrains.annotations.NotNull;

public final class FrontHarmonyMeasurements {

    private FrontHarmonyMeasurements() {}

    public static final HarmonyMeasurement TOTAL_FWHR = new HarmonyMeasurement() {

        @Override
        public @NotNull MeasurementRange getIdealRange(@NotNull Gender gender) {
            return MeasurementRange.of(0, 1); // todo
        }

        @Override
        public @NotNull MeasurementRange getToleranceRange(@NotNull Gender gender) {
            return MeasurementRange.of(0, 1); // todo
        }

        @Override
        public @NotNull String id() {
            return "total-fwhr";
        }

        @Override
        public @NotNull MeasurementReading<Double> measure(@NotNull LandmarkContext landmarks) {
            return MeasurementReading.ratio(
                    landmarks.distanceX(Landmark.CHEEKBONE_LEFT, Landmark.CHEEKBONE_RIGHT) / landmarks.distanceY(Landmark.HAIRLINE, Landmark.CHIN_BOTTOM)
            );
        }
    };
}
