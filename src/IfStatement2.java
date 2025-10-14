import java.util.Scanner;

public class IfStatement2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true){
            String string = getString(scanner,"Inserisci un messaggio: ");
            printing(string);
            System.out.println("Do you want to continue? no to stop ->");
            String answer = scanner.nextLine();
            if(answer.equals("no")){
                scanner.close();
                break;
            }
        }
        scanner.close();
    }
    public static String getString(Scanner scanner, String message){
        System.out.print(message);
        return scanner.nextLine();
    }
    public static void printing(String string){
        if(string.length()>10) System.out.println("Lunghezza maggiore di 10");
            else if (string.length()<10) System.out.println("Lunghezza minore di 10");
                else System.out.println("Lunghezza pari a 10");
    }
}