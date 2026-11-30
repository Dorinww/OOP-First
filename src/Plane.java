public class Plane {

    // declaration
    private String modelPlane;  // fields (campuri)
    private int yearProduction;

    public Plane(String m, int y) {
        modelPlane     = m;
        yearProduction = y;
    }

    Plane() {}


    void decoleaza() {
        System.out.println(modelPlane + " din anul " + yearProduction + " a decolat");
    }

    public static void main(String[] args) {


        Plane plane1 = new Plane("Boeing1", 2000);
        Plane plane2 = new Plane("Boeing2", 2000);
        Plane plane3 = new Plane("Boeing3", 2000);
        Plane plane4 = new Plane("Boeing4", 2000);
        Plane plane5 = new Plane("Boeing5", 2000);

        Plane plane6 = new Plane();

        System.out.println(plane6.modelPlane);     // null
        System.out.println(plane6.yearProduction); // 0

//        System.out.println(plane1.modelPlane);     // null
//        System.out.println(plane1.yearProduction); // 0










    }
}
