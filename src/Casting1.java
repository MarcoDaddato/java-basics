import java.util.Scanner;

public class Casting1 {
    public static void main(String[] args) {
        double a = getValue(); //Getting first value
        double b = getValue(); //Getting second value
        printSum(a, b);
    }
    public static double getValue(){
        Scanner scanner = new Scanner(System.in); //Methods to get value from user input
        System.out.print("Insert a number: ");
        double x = scanner.nextDouble();
        return x;
    }
    public static int getSum(double a, double b){ //Converting double values into integer values
        int c = (int) a;
        int d = (int) b;
        return c+d; //Returning the sum of integer values
    }
    public static void printSum(double a, double b){
        System.out.println("The sum of integer number is : " + getSum(a,b)); //Printing the sum
    }
}