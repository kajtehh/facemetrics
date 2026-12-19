package dev.kajteh.facemetrics.measurement.symmetry;

import dev.kajteh.facemetrics.Gender;
import dev.kajteh.facemetrics.measurement.LandmarkMeasurement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SymmetryMeasurement extends LandmarkMeasurement<Double> {

    @Override
    default double calculateScore(@NotNull Gender gender, @Nullable Double symmetryPercentage) {
        return symmetryPercentage != null ? symmetryPercentage / 10 : 0;
    }
}
