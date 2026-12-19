package dev.kajteh.facemetrics.landmark;

import dev.kajteh.facemetrics.landmark.point.Point;
import dev.kajteh.facemetrics.landmark.point.PointGeometry;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

public record LandmarkContext(@NotNull Map<Landmark, Point> landmarks) {

    public @NotNull Point require(@NotNull Landmark landmark) {
        return Optional.ofNullable(this.landmarks.get(landmark))
                .orElseThrow(() -> new LandmarkMissingException(landmark));
    }
    
    public double distance(Landmark a, Landmark b) {
        return PointGeometry.distance(require(a), require(b));
    }

    /** Odległość w poziomie (wartość bezwzględna). */
    public double distanceX(Landmark a, Landmark b) {
        return PointGeometry.distanceX(require(a), require(b));
    }

    /** Odległość w pionie (wartość bezwzględna). */
    public double distanceY(Landmark a, Landmark b) {
        return PointGeometry.distanceY(require(a), require(b));
    }

    /** Różnica x ze znakiem: b.x - a.x. */
    public double deltaX(Landmark a, Landmark b) {
        return PointGeometry.deltaX(require(a), require(b));
    }

    /** Różnica y ze znakiem: b.y - a.y. */
    public double deltaY(Landmark a, Landmark b) {
        return PointGeometry.deltaY(require(a), require(b));
    }

    /** Kąt wektora from -> to w stopniach (oś Y w dół). */
    public double angle(Landmark from, Landmark to) {
        return PointGeometry.angleDeg(require(from), require(to));
    }

    /** Kąt wewnętrzny w wierzchołku vertex, w stopniach [0, 180]. */
    public double angleAt(Landmark a, Landmark vertex, Landmark b) {
        return PointGeometry.angleAtDeg(require(a), require(vertex), require(b));
    }

    /** Punkt środkowy między dwoma landmarkami. */
    public Point midpoint(Landmark a, Landmark b) {
        return PointGeometry.midpoint(require(a), require(b));
    }
}
