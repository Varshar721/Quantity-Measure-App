public class QuantityMeasurementUC2 {

    // Feet class
    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public boolean isEqualTo(Feet other) {
            if (other == null) return false;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Inches class
    static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        public boolean isEqualTo(Inches other) {
            if (other == null) return false;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Methods
    public static boolean checkFeetEquality(double a, double b) {
        return new Feet(a).isEqualTo(new Feet(b));
    }

    public static boolean checkInchEquality(double a, double b) {
        return new Inches(a).isEqualTo(new Inches(b));
    }

    public static void main(String[] args) {
        System.out.println("Feet Equal: " + checkFeetEquality(1.0, 1.0));
        System.out.println("Inches Equal: " + checkInchEquality(1.0, 2.0));
    }
}