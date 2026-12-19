package dev.kajteh.facemetrics.measurement;

import dev.kajteh.facemetrics.measurement.line.MeasurementLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public record MeasurementReading<T>(
        @NotNull MeasurementType type,
        @Nullable T value,
        @NotNull List<MeasurementLine> lines
) {
    public MeasurementReading {
        lines = List.copyOf(lines);
    }

    public static MeasurementReading<Double> ratio(double value, MeasurementLine... lines) {
        final BigDecimal rounded = BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP);

        return new MeasurementReading<>(MeasurementType.RATIO, rounded.doubleValue(), List.of(lines));
    }
}