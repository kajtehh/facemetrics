package dev.kajteh.facemetrics.measurement.line;

import dev.kajteh.facemetrics.landmark.point.Point;

public record MeasurementLine(Point from, Point to, MeasurementLineStyle style) {
 
    public MeasurementLine(Point from, Point to) {
        this(from, to, MeasurementLineStyle.SOLID);
    }
}