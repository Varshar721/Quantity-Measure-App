public class QuantityMeasurementUC5 {

    // Enum with conversion factors relative to FEET (base unit)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.393701 / 12.0);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }

        public double fromFeet(double valueInFeet) {
            return valueInFeet / toFeetFactor;
        }
    }

    // Quantity class
    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to another unit (instance method)
        public Quantity convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }

            double baseValue = unit.toFeet(value);
            double converted = targetUnit.fromFeet(baseValue);

            return new Quantity(converted, targetUnit);
        }

        // Equality (same as UC3/UC4)
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;
            return Double.compare(unit.toFeet(value), other.unit.toFeet(other.value)) == 0;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // Static conversion API (as required)
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid conversion input");
        }

        double base = source.toFeet(value);
        return target.fromFeet(base);
    }

    // Demo
    public static void main(String[] args) {
        System.out.println(convert(1.0, LengthUnit.FEET, LengthUnit.INCH)); // 12
        System.out.println(convert(3.0, LengthUnit.YARD, LengthUnit.FEET)); // 9
    }
}