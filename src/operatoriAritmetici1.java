import java.util.Scanner;

public class operatoriAritmetici1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = getValue(scanner);
        int b = getValue(scanner);
        System.out.println("The remainder of the two numbers is: " + getRemainder(a,b));
    }
    public static int getValue(Scanner scanner) {
        System.out.print("Insert an integer number: ");
        return scanner.nextInt();
    }
    public static double getRemainder (int a,int b){
        return a%b;
    }
}