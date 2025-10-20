import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
    char[] values = getValues();
        System.out.println(printValue(values));
    }
    public static char getChar(Scanner scanner, String message){
        System.out.print(message);
        return scanner.next().charAt(0);
    }
    public static char[] getValues(){
        Scanner scanner = new Scanner(System.in);
        char[] values = new char[10];
        for (int i = 0; i < 10; i++) {
            values[i] = getChar(scanner, "Insert a character (if you insert a word only the first character will count) -> ");
        }
        scanner.close();
        return values;
    }
    public static String printValue (char[] values){
        int count = 0;
        for(char x:values){
            if (x == 'a') count++;
        }
        return (count>0) ? "a in array: " + count : "0 a in array";
    }
}