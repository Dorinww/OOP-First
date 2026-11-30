public class Car {
    // fields
    private String brandName;
    private String color;

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // constructor


    public Car(String brandName, String color) {
        this.brandName = brandName;
        this.color = color;
    }

    public Car(String brandName) {
        this.brandName = brandName;
    }

    public static void main(String[] args) {
        Car car1 = new Car("Mazda", "green");
        Car car2 = new Car("toyota", "black");
        Car car3 = new Car("Opel");

        System.out.println(car1.brandName);
        System.out.println(car1.color);
    }
}

