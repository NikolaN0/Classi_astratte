public class Rettangolo extends Forma {
        private double a;
        private double b;

        public Rettangolo(double a, double b) {
            this.a = a;
            this.b = b;
        }

        @Override
        public double calcolaArea(double a, double b) {
        return a*b;
        }
}
