package dev.kajteh.facemetrics.measurement;

import org.jetbrains.annotations.NotNull;

public enum MeasurementUnit {
    DEGREES("°"), PERCENT("%"), RATIO(""), SCORE("/100");

    private final String symbol;

    MeasurementUnit(@NotNull String symbol) { this.symbol = symbol; }

    public @NotNull String getSymbol() {
        return this.symbol;
    }
}