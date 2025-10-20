import java.util.Scanner;

public class Array3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int index = getValue(scanner,"Insert the index of array: ");
        int[] values = getArray(index, scanner);
        checkArray(values);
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
    public static int[] getArray(int index,Scanner scanner){
        int[] values = new int[index];
        for (int i=0;i<index;i++){
            values[i] = getValue(scanner,"Insert a value: ");
        }
        return values;
    }
    public static void checkArray(int[] values){
        boolean[] verify = new boolean[values.length];
        for (int i=0;i<values.length;i++){
            for (int j=i+1;j<values.length;j++){
                if(values[i]==values[j]) {
                    verify[j] = true;
                }
                else verify[j] = false;
            }
        }
        for (int i = 0; i < values.length; i++) {
            if(verify[i]){
                values[i] = -1;
            }
            System.out.println(values[i]);
        }
    }
}