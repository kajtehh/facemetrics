package dev.kajteh.facemetrics.landmark.point;

public final class PointGeometry {

    private PointGeometry() {}

    public static double distance(Point a, Point b) {
        return Math.hypot(b.x() - a.x(), b.y() - a.y());
    }

    /** Odległość w poziomie (wartość bezwzględna). */
    public static double distanceX(Point a, Point b) {
        return Math.abs(b.x() - a.x());
    }

    /** Odległość w pionie (wartość bezwzględna). */
    public static double distanceY(Point a, Point b) {
        return Math.abs(b.y() - a.y());
    }

    /** Różnica w poziomie ze znakiem: b.x - a.x. */
    public static double deltaX(Point a, Point b) {
        return b.x() - a.x();
    }

    /** Różnica w pionie ze znakiem: b.y - a.y. */
    public static double deltaY(Point a, Point b) {
        return b.y() - a.y();
    }

    /**
     * Kąt wektora from -> to w stopniach, względem osi X.
     * Zakres (-180, 180]. Uwaga: oś Y w dół, więc dodatni kąt oznacza
     * kierunek "w dół" na obrazie.
     */
    public static double angleDeg(Point from, Point to) {
        return Math.toDegrees(Math.atan2(to.y() - from.y(), to.x() - from.x()));
    }

    /**
     * Kąt wewnętrzny w wierzchołku {@code vertex} między ramionami
     * vertex->a i vertex->b, w stopniach, zakres [0, 180].
     */
    public static double angleAtDeg(Point a, Point vertex, Point b) {
        double ax = a.x() - vertex.x();
        double ay = a.y() - vertex.y();
        double bx = b.x() - vertex.x();
        double by = b.y() - vertex.y();
        double lenA = Math.hypot(ax, ay);
        double lenB = Math.hypot(bx, by);
        if (lenA == 0 || lenB == 0) {
            throw new IllegalArgumentException("Degenerate angle: zero-length arm");
        }
        double cos = (ax * bx + ay * by) / (lenA * lenB);
        cos = Math.max(-1.0, Math.min(1.0, cos)); // ochrona przed błędami zaokrągleń
        return Math.toDegrees(Math.acos(cos));
    }

    /** Punkt środkowy odcinka a-b. */
    public static Point midpoint(Point a, Point b) {
        return new Point((a.x() + b.x()) / 2.0, (a.y() + b.y()) / 2.0);
    }

    /** Obrót punktu wokół środka o podany kąt (stopnie). */
    public static Point rotate(Point p, Point center, double angleDeg) {
        double rad = Math.toRadians(angleDeg);
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);
        double dx = p.x() - center.x();
        double dy = p.y() - center.y();
        return new Point(
                center.x() + dx * cos - dy * sin,
                center.y() + dx * sin + dy * cos);
    }

    /** Stosunek dwóch wartości; rzuca wyjątek przy dzieleniu przez zero. */
    public static double ratio(double numerator, double denominator) {
        if (denominator == 0) {
            throw new ArithmeticException("Ratio denominator is zero");
        }
        return numerator / denominator;
    }
}
