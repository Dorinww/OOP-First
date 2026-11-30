import java.util.Scanner;

public class ZileleSaptamani {

    static void main() {

        int ZiSaptamana = 7;
        String Zile;
        String raspuns;
        boolean bucla;

        Scanner scanner = new Scanner(System.in);


        do {

            System.out.println("Introdu un numar de la 1 la 7: ");

            ZiSaptamana = scanner.nextInt();

            switch (ZiSaptamana) {
                case 1:
                    Zile = "Luni";
                    System.out.println("Este: " + Zile);

                    break;

                case 2:
                    Zile = "Marti";
                    System.out.println("Este: " + Zile);

                    break;

                case 3:
                    Zile = "Miercuri";
                    System.out.println("Este: " + Zile);

                    break;

                case 4:
                    Zile = "Joi";
                    System.out.println("Este: " + Zile);

                    break;

                case 5:
                    Zile = "Vineri";
                    System.out.println("Este: " + Zile);

                    break;

                case 6:
                    Zile = "Sambata";
                    System.out.println("Este: " + Zile);

                    break;

                case 7:
                    Zile = "Duminica";

                    System.out.println("Este: " + Zile);
                    break;

                default:
                    System.out.println("ERROR . Introdu de la 1 la 7 !!!!");
                    break;

            }

            System.out.println("Vrei sa continui mai departe?");
            raspuns = scanner.next();

        }
            while (raspuns.equalsIgnoreCase("Da")) ;
            System.out.println("Programul sa finisat");


    }

}
