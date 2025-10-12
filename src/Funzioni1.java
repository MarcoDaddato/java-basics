import java.util.Scanner;

public class Funzioni1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = getValue(scanner);
        int b = getValue(scanner);
        System.out.print("The sum of numbers is: " + getSum(a,b));
    }
    public static int getValue(Scanner scanner){
        System.out.print("Insert an integer number: ");
        return scanner.nextInt();
    }
    public static int getSum(int a, int b){
        return a+b;
    }
}