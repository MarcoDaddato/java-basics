import java.util.Scanner;

public class OperatoriAritmetici2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = getValue(scanner, "Insert the dividend: ");
        int b = getValue(scanner, "Insert the divider: ");
        System.out.println("The division of the two values is : " + getDivision(a,b));
    }
    public static int getValue(Scanner scanner, String message){
        System.out.print(message);
        int a = scanner.nextInt();
        if (a == 0){
            throw new IllegalArgumentException("The divider can't be 0!");
        }
        else return a;
    }
    public static double getDivision (int a, int b){
        double division = (double)a/(double)b;
        return division;
    }
}