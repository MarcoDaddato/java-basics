import java.util.Scanner;

public class OperatoriAssegnazione {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            int first = getValue(scanner, "Insert the first value: ");
            int second = getValue(scanner, "Insert the second value: ");
            System.out.println("The result of the operation is: " + getOperation(first, second));
            System.out.print("Do you want to continue? no to stop -> ");
            String answer = scanner.next();
            if (answer.equals("no")) {
                break;
            }
        }
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        System.out.print(message);
        return scanner.nextInt();
    }
    public static int getOperation(int a, int b){
        a += 4;
        b += 6;
        return a*b;
    }
}