public class Casting2 {
    public static void main(String[] args) {
        char a = 'a';
        char b = 'b';
        System.out.print("The sum of Ascii code is: " + getAsciiSum(a,b));
    }
    public static int getAsciiSum(char a, char b){
        int sum = (int) a + (int) b;
        return sum;
    }
}