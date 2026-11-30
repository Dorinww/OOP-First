// program pentru testarea clasei Circle
public class TestCircle {
    public static void main(String[] args) {

        // cream obiect al clasei Circle cu numele c1
        Circle c1 = new Circle(2.0, "blue"); // folosim al treilea constructor
        System.out.println("Radius = " + c1.getRadius() + " Culoare - " +
                c1.getColor() + " Suprafata = " + c1.getArea());

        // cream obiect al clasei Circle cu numele c2
        Circle c2 = new Circle(2.0); // folosim al doilea constructor
        System.out.println("Radius = " + c2.getRadius() + " Culoare - " +
                c2.getColor() + " Suprafata = " + c2.getArea());

        // cream obiect al clasei Circle cu numele c3
        Circle c3 = new Circle(); // folosim primul constructor
        System.out.println("Radius = " + c3.getRadius() + " Culoare - " +
                c3.getColor() + " Suprafata = " + c3.getArea());
    }
}