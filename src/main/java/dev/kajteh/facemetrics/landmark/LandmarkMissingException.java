package dev.kajteh.facemetrics.landmark;

import org.jetbrains.annotations.NotNull;

public class LandmarkMissingException extends IllegalArgumentException {

    public LandmarkMissingException(@NotNull Landmark landmark) {
        super("Landmark missing: " + landmark);
    }
}
