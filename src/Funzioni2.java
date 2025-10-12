import java.util.Scanner;

public class Funzioni2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String string = getString(scanner);
        System.out.println("The lenght of the string is: " + getLenght(string));
    }
    public static String getString (Scanner scanner){
        System.out.print("Insert whatever you want: ");
        return scanner.nextLine();
    }
    public static int getLenght (String string){
        return string.length();
    }
}