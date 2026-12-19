package dev.kajteh.facemetrics.measurement;

import dev.kajteh.facemetrics.measurement.harmony.HarmonyMeasurement;

import java.util.Set;

import static dev.kajteh.facemetrics.measurement.harmony.impl.FrontHarmonyMeasurements.TOTAL_FWHR;

public final class MeasurementCategories {

    private MeasurementCategories() {}

    public static final Set<HarmonyMeasurement> FRONT_HARMONY = Set.of(
            TOTAL_FWHR
    );
}
