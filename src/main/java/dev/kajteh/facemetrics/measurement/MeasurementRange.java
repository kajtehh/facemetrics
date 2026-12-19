package dev.kajteh.facemetrics.measurement;

public record MeasurementRange(double min, double max) {

    public static MeasurementRange of(final double min, final double max) {
        return new MeasurementRange(min, max);
    }

    public MeasurementRange {
        if (min > max) {
            throw new IllegalArgumentException("min > max: " + min + " > " + max);
        }
    }

    public boolean contains(double value) {
        return value >= min && value <= max;
    }

    public double distanceTo(double value) {
        if (value < min) {
            return min - value;
        }

        if (value > max) {
            return value - max;
        }

        return 0.0;
    }
}
