import java.util.Scanner;

public class CicloFor2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int value = getValue(scanner,"Insert a value: ");
        int printValue = getValue(scanner, "How many values do you want to print before " + value +"? ->");
        printingValues(value, printValue);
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
    public static void printingValues (int a, int b){
        for(int i=0;i<b;i++){
            System.out.print(a + " ");
            a--;
        }
    }
}