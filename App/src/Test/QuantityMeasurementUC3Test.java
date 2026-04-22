import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementUC3Test {

    @Test
    void testFeetToFeet_SameValue() {
        var q1 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testInchToInch_SameValue() {
        var q1 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.INCH);
        var q2 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.INCH);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testFeetToInch_Equivalent() {
        var q1 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC3.Quantity(12.0, QuantityMeasurementUC3.LengthUnit.INCH);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testInchToFeet_Equivalent() {
        var q1 = new QuantityMeasurementUC3.Quantity(12.0, QuantityMeasurementUC3.LengthUnit.INCH);
        var q2 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testDifferentValues() {
        var q1 = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);
        var q2 = new QuantityMeasurementUC3.Quantity(2.0, QuantityMeasurementUC3.LengthUnit.FEET);

        assertFalse(q1.equals(q2));
    }

    @Test
    void testSameReference() {
        var q = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);
        assertTrue(q.equals(q));
    }

    @Test
    void testNullComparison() {
        var q = new QuantityMeasurementUC3.Quantity(1.0, QuantityMeasurementUC3.LengthUnit.FEET);
        assertFalse(q.equals(null));
    }

    @Test
    void testInvalidUnit() {
        assertThrows(IllegalArgumentException.class, () -> {
            new QuantityMeasurementUC3.Quantity(1.0, null);
        });
    }
}