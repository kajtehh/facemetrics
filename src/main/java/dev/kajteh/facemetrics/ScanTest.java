package dev.kajteh.facemetrics;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.kajteh.facemetrics.landmark.Landmark;
import dev.kajteh.facemetrics.landmark.LandmarkContext;
import dev.kajteh.facemetrics.landmark.point.Point;
import dev.kajteh.facemetrics.measurement.MeasurementCategories;
import dev.kajteh.facemetrics.measurement.MeasurementScanner;

import java.util.Map;
import java.util.logging.Logger;

public final class ScanTest {

    private static final Logger LOGGER = Logger.getLogger(ScanTest.class.getName());

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public static void main(String[] args) {
        final LandmarkContext landmarks = new LandmarkContext(Map.of(
                Landmark.HAIRLINE, new Point(5, 3),

                Landmark.CHEEKBONE_LEFT, new Point(0, 8),
                Landmark.CHEEKBONE_RIGHT, new Point(10, 8),

                Landmark.CHIN_BOTTOM, new Point(5, 10)
        ));

        final ScanResult result = MeasurementScanner.scan(
                MeasurementCategories.FRONT_HARMONY,
                landmarks,
                Gender.MALE
        );

        LOGGER.info(GSON.toJson(result));
    }
}
