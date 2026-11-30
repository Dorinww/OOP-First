package pack4;

public class CutieDemo {

    public static void main(String[] args) {
        //declaram, alocam memorie si initializam
        //obiectele tipului/clasei Cutie
        Cutie cutiaMea1 = new Cutie(10, 20, 15);
        Cutie cutiaMea2 = new Cutie(3, 6, 9);

        double vol;

        //primim volumul primei cutii
        vol = cutiaMea1.volum();
        System.out.println("Volumul este egal cu " + vol);

        //primim volumul celei de-a doua cutie
        vol = cutiaMea2.volum();
        System.out.println("Volumul este egal cu " + vol);
    }

}
