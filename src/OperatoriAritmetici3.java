import java.util.Scanner;

public class OperatoriAritmetici3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = getValue(scanner, "Insert the first value: ");
        double b = getValue(scanner, "Insert the second value: ");
        double c = getValue(scanner, "Insert the third value: ");
        System.out.print("The average of the three values is: " + getAverage(a,b,c));
    }
    public static double getValue(Scanner scanner, String message){
        System.out.print(message);
        return scanner.nextDouble();
    }
    public static double getAverage(double a, double b, double c){
        return (a+b+c)/3;
    }
}