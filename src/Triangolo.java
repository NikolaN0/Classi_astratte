public class Triangolo extends Forma {
    double h;
    double b;
    public Triangolo(double h, double b) {
        this.h = h;
        this.b = b;
    }
    public double calcolaArea(double h, double b){
        return (h*b)/2;
    }
}
