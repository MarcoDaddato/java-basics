import java.util.Scanner;

public class CicloFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = getValue(scanner,"Insert a value: ");
        for (int i = 1; i <= 10 ; i++) {
            System.out.println(value + " * " + i + " = " + gettingMultiples(value,i));
        }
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
    public static int gettingMultiples (int a, int i){
        return a*i;
    }
}