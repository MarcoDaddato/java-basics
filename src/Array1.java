public class Array1 {
    public static void main(String[] args) {
        System.out.println("The final sum is: " + gettingAndPrintingArray());
    }
    public static int gettingAndPrintingArray(){
        int[] values = new int[10];
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            values[i] = i+1;
            sum += values[i];
        }
        return sum;
    }
}