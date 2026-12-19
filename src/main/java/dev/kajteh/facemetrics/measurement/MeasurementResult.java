package dev.kajteh.facemetrics.measurement;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record MeasurementResult<TYPE>(
        @NotNull String id,
        @Nullable TYPE value,
        double score
        //@NotNull List<MeasurementLine> lines
        //@NotNull List<Landmark> landmarks
) {
    public static <TYPE, CONTEXT> MeasurementResult<TYPE> of(@NotNull Measurement<TYPE, CONTEXT> measurement, @NotNull MeasurementReading<TYPE> reading, double score) {
        return new MeasurementResult<>(measurement.id(), reading.value(), score);
    }
}
