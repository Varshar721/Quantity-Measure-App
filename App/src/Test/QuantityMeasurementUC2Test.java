import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementUC2Test {

    @Test
    void givenSameFeetValues_shouldReturnTrue() {
        assertTrue(QuantityMeasurementUC2.checkFeetEquality(1.0, 1.0));
    }

    @Test
    void givenDifferentFeetValues_shouldReturnFalse() {
        assertFalse(QuantityMeasurementUC2.checkFeetEquality(1.0, 2.0));
    }

    @Test
    void givenSameInchValues_shouldReturnTrue() {
        assertTrue(QuantityMeasurementUC2.checkInchEquality(2.0, 2.0));
    }

    @Test
    void givenDifferentInchValues_shouldReturnFalse() {
        assertFalse(QuantityMeasurementUC2.checkInchEquality(1.0, 3.0));
    }

    @Test
    void givenNullComparison_shouldReturnFalse() {
        QuantityMeasurementUC2.Feet f = new QuantityMeasurementUC2.Feet(1.0);
        assertFalse(f.isEqualTo(null));
    }

    @Test
    void givenSameReference_shouldReturnTrue() {
        QuantityMeasurementUC2.Inches i = new QuantityMeasurementUC2.Inches(1.0);
        assertTrue(i.isEqualTo(i));
    }
}