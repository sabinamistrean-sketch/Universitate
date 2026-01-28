import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        System.out.println("Intrare in program:");
        Scanner sc = new Scanner(System.in);

        ArrayList<StudentNou> studenti = new ArrayList<>();

        String facultate;
        while (true) {
            System.out.println("Introduceti facultatea - Matematica/ Informatica");
            facultate = sc.nextLine();
            if (facultate.equalsIgnoreCase("Matematica") || facultate.equalsIgnoreCase("Informatica")) {
                System.out.println("A fost aleasa facultatea " + facultate);
                break;
            } else {
                System.out.println("Try again.");
            }
        }
        while (true) {
            System.out.println("Doriti sa introduceti studenti noi? (Da / Nu)");
            String raspuns = sc.nextLine();
            if (raspuns.equalsIgnoreCase("Da")) {
                System.out.println("Vom crea grupe noi.");
            } else if (raspuns.equalsIgnoreCase("Nu")) {
                break;
            }

            StudentNou student1 = new StudentNou();

            System.out.println("Numele grupei?");
            student1.setNumeGrupa(sc.nextLine());

            System.out.println("Numele studentului?");
            student1.setNumeStudent(sc.nextLine());

            System.out.println("Anul nasterii a studentului?");
            student1.setAnNastere(sc.nextInt());
            sc.nextLine();

            System.out.println("Specialitatea aleasa?");
            student1.setSpecialitatea(sc.nextLine());

            System.out.println("Introduceti nota test 1: ");
            student1.setNotaTest1(sc.nextInt());
            System.out.println("Introduceti nota test 2: ");
            student1.setNotaTest2(sc.nextInt());
            System.out.println("Introduceti nota Examen: ");
            student1.setNotaExamen(sc.nextInt());
            sc.nextLine();
            studenti.add(student1);
        }

        for (StudentNou s : studenti) {
            System.out.println("----------->");
            System.out.println(s.afisareStudent());
        }

       System.out.println("Iesire din program.");
    }
}

