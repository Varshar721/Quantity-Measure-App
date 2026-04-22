public class QuantityMeasurementUC6 {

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

        public double fromFeet(double value) {
            return value / toFeetFactor;
        }
    }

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

        // ✅ UC6 ADD METHOD (CORE LOGIC)
        public Quantity add(Quantity other) {
            if (other == null || other.unit == null) {
                throw new IllegalArgumentException("Invalid quantity");
            }

            // convert both to base (feet)
            double thisInFeet = this.unit.toFeet(this.value);
            double otherInFeet = other.unit.toFeet(other.value);

            // add
            double sumInFeet = thisInFeet + otherInFeet;

            // convert back to this.unit
            double result = this.unit.fromFeet(sumInFeet);

            return new Quantity(result, this.unit);
        }

        // static version (optional)
        public static Quantity add(Quantity q1, Quantity q2) {
            return q1.add(q2);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            return Double.compare(
                    unit.toFeet(value),
                    other.unit.toFeet(other.value)
            ) == 0;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity q2 = new Quantity(12.0, LengthUnit.INCH);

        Quantity result = q1.add(q2);

        System.out.println(result); // 2.0 FEET
    }
}