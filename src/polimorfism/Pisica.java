package polimorfism;

public class Pisica extends Animal {
    @Override
    public void sound(){
        System.out.println("Miau");
    }

    static void main() {
        Animal obj = new Pisica();
        obj.sound();

        Animal obj2 = new Caine();
        obj2.sound();
    }
}
