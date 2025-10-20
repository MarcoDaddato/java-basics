import java.util.Scanner;

public class CicliAvanzati2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = getValue(scanner,"Insert a value: ");
        printingValues(value);
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        while (true){
            System.out.print(message);
            if(scanner.hasNextInt()) return scanner.nextInt();
            else{
                scanner.next();
                System.out.println("Insert a valid value");
            }
        }
    }
    public static void printingValues(int a){
        for (int i = 1; i <= a; i++) {
            if(i==5) continue;
            else System.out.print(i + " ");
        }
    }
}