import java.util.Scanner;

public class Switch2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char character = getChar(scanner, "Insert an algebraic character: ");
        System.out.println(checkCharacter(character));
        scanner.close();
    }
    public static char getChar(Scanner scanner, String message){
        System.out.print(message);
        return scanner.next().charAt(0);
    }
    public static String checkCharacter(char a){
        switch (a){
            case '+': return "+ addition";
            case '-': return "- substraction";
            case '*': return "* multiplication";
            case '/': return "/ division";
            default: return "Character not valid";
        }
    }
}