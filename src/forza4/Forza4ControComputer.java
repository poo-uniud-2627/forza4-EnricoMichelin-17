package forza4;

import java.util.Scanner;

/** Una persona (ROSSO, comincia) contro il computer, nel terminale. */
public class Forza4ControComputer {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Computer computer = scegliComputer(in);
        System.out.println("Giochi contro: " + computer);

        Forza4 p = new Forza4();
        System.out.println(p);

        while (p.getTurno() != null) {
            if (p.getTurno() == Disco.ROSSO) {
                int colonna = leggiIntero(in, "La tua colonna (0-6): ");
                try {
                    p.gioca(colonna);
                } catch (IllegalArgumentException e) {
                    System.out.println("Mossa non valida, riprova.");
                    continue;
                }
            } else {
                int colonna = computer.sceglieColonna(p);
                p.gioca(colonna);
                System.out.println("Il computer gioca in colonna " + colonna);
            }
            System.out.println(p);
        }

        Disco vincitore = p.getVincitore();
        System.out.println(vincitore == null ? "Pari." : "Vince " + vincitore + ".");

        System.out.println("Cronaca:");
        for (Mossa m : p.getMosse()) {
            System.out.println(m);
        }
    }

    private static Computer scegliComputer(Scanner in) {
        Computer scelto = null;
        while (scelto == null) {
            int n = leggiIntero(in, "Contro quale computer? 1 = prima colonna valida, 2 = colonna a caso: ");
            if (n == 1) scelto = new PrimaValida();
            else if (n == 2) scelto = new ACaso();
        }
        System.out.print("Distratto? (s/n): ");
        if (in.nextLine().trim().equalsIgnoreCase("s")) {
            scelto = new Distratto(scelto);
        }
        return scelto;
    }

    private static int leggiIntero(Scanner in, String domanda) {
        while (true) {
            System.out.print(domanda);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Scrivi un numero.");
            }
        }
    }
}
