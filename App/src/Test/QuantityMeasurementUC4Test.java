import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementUC4Test {

    @Test
    void testYardToFeet() {
        var q1 = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.YARD);
        var q2 = new QuantityMeasurementUC4.Quantity(3.0, QuantityMeasurementUC4.LengthUnit.FEET);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testYardToInch() {
        var q1 = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.YARD);
        var q2 = new QuantityMeasurementUC4.Quantity(36.0, QuantityMeasurementUC4.LengthUnit.INCH);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testCentimeterToInch() {
        var q1 = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.CENTIMETER);
        var q2 = new QuantityMeasurementUC4.Quantity(0.393701, QuantityMeasurementUC4.LengthUnit.INCH);

        assertTrue(q1.equals(q2));
    }

    @Test
    void testCentimeterToFeet_NotEqual() {
        var q1 = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.CENTIMETER);
        var q2 = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.FEET);

        assertFalse(q1.equals(q2));
    }

    @Test
    void testMultiUnit_Transitive() {
        var yard = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.YARD);
        var feet = new QuantityMeasurementUC4.Quantity(3.0, QuantityMeasurementUC4.LengthUnit.FEET);
        var inch = new QuantityMeasurementUC4.Quantity(36.0, QuantityMeasurementUC4.LengthUnit.INCH);

        assertTrue(yard.equals(feet));
        assertTrue(feet.equals(inch));
        assertTrue(yard.equals(inch));
    }

    @Test
    void testSameReference() {
        var q = new QuantityMeasurementUC4.Quantity(2.0, QuantityMeasurementUC4.LengthUnit.YARD);
        assertTrue(q.equals(q));
    }

    @Test
    void testNullComparison() {
        var q = new QuantityMeasurementUC4.Quantity(1.0, QuantityMeasurementUC4.LengthUnit.FEET);
        assertFalse(q.equals(null));
    }

    @Test
    void testInvalidUnit() {
        assertThrows(IllegalArgumentException.class, () -> {
            new QuantityMeasurementUC4.Quantity(1.0, null);
        });
    }
}