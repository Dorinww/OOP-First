import java.util.Scanner;
import java.util.InputMismatchException;
import java.time.Year;

public class Student2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Intrare in program...");

        String facultyName;
        String answer;
        String groupName = "";

        do {
            boolean addStudents = false;

            // 1. Validare facultate in bucla
            while (true) {
                System.out.print("Introducere facultate (Matematica/Informatica): ");
                facultyName = scanner.nextLine().trim();
                System.out.println("----------------");

                if (facultyName.equalsIgnoreCase("matematica") || facultyName.equalsIgnoreCase("informatica")) {
                    facultyName = facultyName.substring(0, 1).toUpperCase() + facultyName.substring(1).toLowerCase();
                    System.out.println("A fost aleasa facultatea de " + facultyName + ".");
                    System.out.println("--------------------");
                    break;
                } else {
                    System.out.println("EROARE: Ati introdus o varianta gresita. Va rugam incercati din nou!");
                }
            }

            // 2. Validare raspuns Da/Nu in bucla
            while (true) {
                System.out.print("Doriti sa introduceti studenti noi (Da/Nu): ");
                answer = scanner.nextLine().trim();

                if (answer.equalsIgnoreCase("da")) {
                    System.out.print("Creati numele grupei noi: ");
                    groupName = scanner.nextLine().trim();
                    System.out.println("--------------------");
                    addStudents = true;
                    break;
                } else if (answer.equalsIgnoreCase("nu")) {
                    System.out.println("Iesire din program...");
                    scanner.close();
                    System.exit(0);
                } else {
                    System.out.println("EROARE: Raspuns invalid. Scrieti 'Da' sau 'Nu'!");
                }
            }

            if (addStudents) {
                System.out.println("Introducerea studentilor grupei " + groupName + "...");
                studentInfo(scanner, facultyName.toLowerCase());
            }

            // 3. Validare reluare program
            while (true) {
                System.out.print("Doriti sa efectuati operatiunea din nou? (Da/Nu): ");
                answer = scanner.nextLine().trim();
                if (answer.equalsIgnoreCase("da") || answer.equalsIgnoreCase("nu")) {
                    break;
                } else {
                    System.out.println("EROARE: Scrieti doar 'Da' sau 'Nu'!");
                }
            }

        } while (answer.equalsIgnoreCase("Da"));

        System.out.println("Iesire din program...");
        scanner.close();
    }

    public static void studentInfo(Scanner scanner, String faculty) {

        int currentYear = Year.now().getValue();

        System.out.print("Introduceti numele studentului: ");
        String studentName = scanner.nextLine().trim();
        System.out.println("--------------------");

        // 4. Validare an nastere + protectie daca se introduc litere
        int birthYear = 0;
        int age = 0;
        while (true) {
            System.out.print("Introduceti anul nasterii: ");
            try {
                birthYear = scanner.nextInt();
                scanner.nextLine(); // Curatam buffer-ul
                age = currentYear - birthYear;

                if (age > 125 || age <= 17) {
                    System.out.println("EROARE: Varsta studentului (" + age + " ani) este invalida (trebuie sa fie intre 18 si 125 ani). Incercati din nou!");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("EROARE: Va rugam introduceti un an valid (doar cifre)!");
                scanner.nextLine(); // Curatam textul gresit din Scanner
            }
        }
        System.out.println("--------------------");

        System.out.println("Student: " + studentName + ", Varsta: " + age + " ani.");
        System.out.println("--------------------");

        // 5. Validare specialitate in bucla
        String specialty = "";
        while (true) {
            if (faculty.equals("matematica")) {
                System.out.print("Introduceti specialitatea (Algebra/Geometrie/Calcul_Integral): ");
                String userInput = scanner.nextLine().trim().toLowerCase();

                if (userInput.equals("algebra")) {
                    specialty = "Algebra";
                    break;
                } else if (userInput.equals("geometrie")) {
                    specialty = "Geometrie";
                    break;
                } else if (userInput.equals("calcul_integral")) {
                    specialty = "Calcul Integral";
                    break;
                } else {
                    System.out.println("EROARE: Specialitate invalida. Incercati din nou!");
                }
            } else {
                System.out.print("Introduceti specialitatea (Programare/Baze_de_Date/Retele): ");
                String userInput = scanner.nextLine().trim().toLowerCase();

                if (userInput.equals("programare")) {
                    specialty = "Programare";
                    break;
                } else if (userInput.equals("baze_de_date")) {
                    specialty = "Baze de Date";
                    break;
                } else if (userInput.equals("retele")) {
                    specialty = "Retele";
                    break;
                } else {
                    System.out.println("EROARE: Specialitate invalida. Incercati din nou!");
                }
            }
        }

        System.out.println("--------------------");
        System.out.println("A fost aleasa specialitatea: " + specialty);
        System.out.println("--------------------");

        // 6. Citirea notelor
        System.out.println("Introduceti notele (intre 1 si 10):");
        double test1Grade = readGrade(scanner, "Nota test 1: ");
        double test2Grade = readGrade(scanner, "Nota test 2: ");
        double examGrade = readGrade(scanner, "Nota examen: ");

        System.out.println("--------------------");
        System.out.println("Se calculeaza media...");
        double average = (test1Grade + test2Grade + examGrade) / 3.0;

        System.out.printf("Media este: %.2f\n", average);

        if (average >= 5.0) {
            System.out.println("Felicitari!!! Esti promovat.");
        } else {
            System.out.println("Nu ati trecut, incercati in semestrul urmator.");
        }
        System.out.println("--------------------");
    }

    // Metoda ajutatoare care cere o nota pana cand este introdusa corect
    public static double readGrade(Scanner scanner, String promptMessage) {
        double grade = 0;
        while (true) {
            System.out.print(promptMessage);
            try {
                grade = scanner.nextDouble();
                scanner.nextLine(); // Curatam buffer-ul

                if (grade >= 1.0 && grade <= 10.0) {
                    return grade;
                } else {
                    System.out.println("EROARE: Nota trebuie sa fie intre 1 si 10. Incercati din nou!");
                }
            } catch (InputMismatchException e) {
                System.out.println("EROARE: Va rugam introduceti un numar valid (ex: 8.5)!");
                scanner.nextLine(); // Curatam textul gresit din Scanner
            }
        }
    }
}