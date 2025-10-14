import java.util.Scanner;

public class IfStatement1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true){
            int value = getValue(scanner, "Insert an integer value (multiple fo 3 or 5 to get a surprise!!) -> ");
            printing(value);
            System.out.print("Do you want to continue? no to stop -> ");
            String answer = scanner.next();
            if(answer.equals("no")) {
                scanner.close();
                break;
            }
        }
        scanner.close();
    }
    public static int getValue(Scanner scanner, String message){
        System.out.print(message);
        if(scanner.hasNextInt()){
            return scanner.nextInt();
        } else throw new IllegalStateException("That's not an integer value!! Restart and try again");
    }
    public static void printing(int a){
        if(a%3==0 && a%5==0) System.out.println("FizzBuzz");
            else if (a%3==0) System.out.println("Fizz");
                else if (a%5==0) System.out.println("Buzz");
                    else System.out.println("Sorry, no surprise");
    }
}