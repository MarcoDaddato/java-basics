import java.util.Scanner;

public class OperatoriLogici2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            int value = getValue(scanner, "Insert a value: ");
            evenOrOdd(value);
            System.out.println("Do you want to continue? no to stop -> ");
            String answer = scanner.next();
            if (answer.equals("no")){
                break;
            }
        }
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        System.out.print(message);
        return scanner.nextInt();
    }
    public static void evenOrOdd(int a){
        if(a%2==0){
            System.out.println("The value is even");
        }
        else System.out.println("The value is odd");
    }
}