import java.util.Scanner;

public class CicloWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = getValue(scanner,"Insert a value: ");
        summingAndPrinting(value);
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        while (true){
            System.out.print(message);
            if (scanner.hasNextInt()){
                return scanner.nextInt();
            }
            else {
                scanner.next();
                System.out.println("Insert a valid value");
            }
        }
    }
    public static void summingAndPrinting(int a){
        int sum = 0;
        while(true){
            if(a==0){
                break;
            }
            else {
                a--;
                sum += a;
            }
        }
        System.out.println("The final sum is: " + sum);
    }
}