class SimpleInheritance {
    public static void main(String[] args) {
        A superOb = new A();
        B subOb = new B();

        // superclasa poate fi folosita desinestatator
        superOb.i = 10;
        superOb.j = 20;
        System.out.println("Continutul obiectului superOb: ");
        superOb.showij();
        System.out.println();

        /* sublclasa are acces la toti membrii
        superclasei sale
        */
        subOb.i = 7;
        subOb.j = 8;

        
        subOb.i = 7;
        subOb.j = 8;
        subOb.k = 9;
        System.out.println("Continutul obiectului superOb: ");
        subOb.showij();
        subOb.showk();

        System.out.println();
        System.out.println("Suma i, j si k in obiectului subOb: ");
        subOb.sum();
    }
}