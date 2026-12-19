package dev.kajteh.facemetrics.measurement;

import dev.kajteh.facemetrics.Gender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Measurement<TYPE, CONTEXT> {

    @NotNull String id();

    //@NotNull MeasurementCategories category();

    //@NotNull MeasurementType type();

    @NotNull MeasurementReading<TYPE> measure(@NotNull CONTEXT context);

    double calculateScore(@NotNull Gender gender, @Nullable TYPE type);
}
