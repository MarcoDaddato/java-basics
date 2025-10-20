import java.util.Scanner;

public class Switch1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = getValue(scanner, "Inserisci un valore tra 1 e 7: ");
        controlloGiorno(value);
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        while (true){
            System.out.print(message);
            if(scanner.hasNextInt()){
                return scanner.nextInt();
            } else {
                scanner.next();
                System.out.println("Inserisci un valore valido");
            }
        }
    }
    public static void controlloGiorno(int a){
        switch (a){
            case 1:
                System.out.println("Lunedì");
                break;
            case 2:
                System.out.println("Martedì");
                break;
            case 3:
                System.out.println("Mercoledì");
                break;
            case 4:
                System.out.println("Giovedì");
                break;
            case 5:
                System.out.println("Venerdì");
                break;
            case 6:
                System.out.println("Sabato");
                break;
            case 7:
                System.out.println("Domenica");
                break;
            default:
                System.out.println("Riavvia il programma e inserisci un valore valido");
        }
    }
}