package OOP.Object2;

public class Main {
    public static void main(String[] args) {
        Auto auto = new Auto(1598, "FC275DP","Alfa Romeo","Giulietta 1.6 MJ");
        System.out.println("L'auto in questione è: " + auto.getMarca() + " " + auto.getModello());
        System.out.println("La cilindrata dell'auto è: " + auto.getCilindrata());
        System.out.println("La targa dell'auto è: " + auto.getTarga());
    }
}