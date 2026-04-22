import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementUC6Test {

    private static final double EPS = 1e-6;

    @Test
    void testFeetPlusFeet() {
        var q1 = new QuantityMeasurementUC6.Quantity(1, QuantityMeasurementUC6.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC6.Quantity(2, QuantityMeasurementUC6.LengthUnit.FEET);

        assertEquals(
                new QuantityMeasurementUC6.Quantity(3, QuantityMeasurementUC6.LengthUnit.FEET),
                q1.add(q2)
        );
    }

    @Test
    void testFeetPlusInches() {
        var q1 = new QuantityMeasurementUC6.Quantity(1, QuantityMeasurementUC6.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC6.Quantity(12, QuantityMeasurementUC6.LengthUnit.INCH);

        assertEquals(
                new QuantityMeasurementUC6.Quantity(2, QuantityMeasurementUC6.LengthUnit.FEET),
                q1.add(q2)
        );
    }

    @Test
    void testInchPlusFeet() {
        var q1 = new QuantityMeasurementUC6.Quantity(12, QuantityMeasurementUC6.LengthUnit.INCH);
        var q2 = new QuantityMeasurementUC6.Quantity(1, QuantityMeasurementUC6.LengthUnit.FEET);

        assertEquals(
                new QuantityMeasurementUC6.Quantity(24, QuantityMeasurementUC6.LengthUnit.INCH),
                q1.add(q2)
        );
    }

    @Test
    void testZero() {
        var q1 = new QuantityMeasurementUC6.Quantity(5, QuantityMeasurementUC6.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC6.Quantity(0, QuantityMeasurementUC6.LengthUnit.INCH);

        assertEquals(q1, q1.add(q2));
    }

    @Test
    void testNegative() {
        var q1 = new QuantityMeasurementUC6.Quantity(5, QuantityMeasurementUC6.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC6.Quantity(-2, QuantityMeasurementUC6.LengthUnit.FEET);

        assertEquals(
                new QuantityMeasurementUC6.Quantity(3, QuantityMeasurementUC6.LengthUnit.FEET),
                q1.add(q2)
        );
    }

    @Test
    void testNull() {
        var q1 = new QuantityMeasurementUC6.Quantity(1, QuantityMeasurementUC6.LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class, () -> q1.add(null));
    }
}