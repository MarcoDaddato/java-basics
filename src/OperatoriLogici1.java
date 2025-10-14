import java.util.Scanner;

public class OperatoriLogici1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int first = getValue(scanner, "Insert the first value: ");
        int second =getValue(scanner, "Insert the second value: ");
        int comparison = getValue(scanner, "Insert the comparison number: ");
        Comparison(first,second,comparison);
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        System.out.print(message);
        return scanner.nextInt();
    }
    public static void Comparison(int a, int b, int c){
        boolean verify;
        if((c>a && c<b) || (c>b && c<a)){
            verify=true;
            System.out.println("The comparison value is between the two values -> (a)" + a +" (Comparison)" +c+ " (b)"+ b+"\nThe result is: "+ verify);
        }
        else {
            verify=false;
            System.out.println("The comparison value is not between the two values -> (a)"+a + " (Comparison)"+c+" (b)"+b+"\nThe result is: "+verify);
        }
    }
}