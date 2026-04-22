import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementUC5Test {

    private static final double EPS = 1e-6;

    @Test
    void testFeetToInches() {
        assertEquals(12.0,
                QuantityMeasurementUC5.convert(1.0,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                EPS);
    }

    @Test
    void testInchesToFeet() {
        assertEquals(2.0,
                QuantityMeasurementUC5.convert(24.0,
                        QuantityMeasurementUC5.LengthUnit.INCH,
                        QuantityMeasurementUC5.LengthUnit.FEET),
                EPS);
    }

    @Test
    void testYardsToInches() {
        assertEquals(36.0,
                QuantityMeasurementUC5.convert(1.0,
                        QuantityMeasurementUC5.LengthUnit.YARD,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                EPS);
    }

    @Test
    void testCentimeterToInch() {
        assertEquals(1.0,
                QuantityMeasurementUC5.convert(2.54,
                        QuantityMeasurementUC5.LengthUnit.CENTIMETER,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                1e-3); // small tolerance
    }

    @Test
    void testSameUnit() {
        assertEquals(5.0,
                QuantityMeasurementUC5.convert(5.0,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.FEET),
                EPS);
    }

    @Test
    void testZero() {
        assertEquals(0.0,
                QuantityMeasurementUC5.convert(0.0,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                EPS);
    }

    @Test
    void testNegative() {
        assertEquals(-12.0,
                QuantityMeasurementUC5.convert(-1.0,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                EPS);
    }

    @Test
    void testInvalidUnit() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityMeasurementUC5.convert(1.0, null,
                        QuantityMeasurementUC5.LengthUnit.FEET));
    }

    @Test
    void testNaN() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityMeasurementUC5.convert(Double.NaN,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.INCH));
    }

    @Test
    void testRoundTrip() {
        double value = 5.0;

        double converted = QuantityMeasurementUC5.convert(
                QuantityMeasurementUC5.convert(value,
                        QuantityMeasurementUC5.LengthUnit.FEET,
                        QuantityMeasurementUC5.LengthUnit.INCH),
                QuantityMeasurementUC5.LengthUnit.INCH,
                QuantityMeasurementUC5.LengthUnit.FEET);

        assertEquals(value, converted, EPS);
    }
}