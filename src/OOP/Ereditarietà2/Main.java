package OOP.Ereditarietà2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double base = inputLato(scanner, "Inserisci la lunghezza della base: ");
        double altezza = inputLato(scanner,"Inserisci il valore dell'altezza: ");

        Forma forma = new Forma(base, altezza);
        forma.calcolaArea(base, altezza);

        Rettangolo rettangolo = new Rettangolo(base, altezza);
        rettangolo.calcolaArea(base,altezza);
    }

    public static double inputLato(Scanner scanner, String message){
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Inserisci un valore valido");
                scanner.next();
            }
        }
    }
}
