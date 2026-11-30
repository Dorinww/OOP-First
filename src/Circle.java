// definim clasa Circle
public class Circle {

    // variabile cu acces privat
    private double radius;
    private String color;

    // Constructori (supraîncărcați)
    public Circle() { // primul constructor
        radius = 1.0;
        color = "red";
    }

    public Circle(double r) { // al doilea constructor
        radius = r;
        color = "red";
    }

    public Circle(double r, String c) { // al treilea constructor
        radius = r;
        color = c;
    }

    // metode cu acces public
    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }
}
