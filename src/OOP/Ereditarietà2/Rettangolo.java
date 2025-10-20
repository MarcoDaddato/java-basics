package OOP.Ereditarietà2;

public class Rettangolo extends Forma{
    public Rettangolo(double lato, double altezza) {
        super(lato, altezza);
    }

    @Override
    public void calcolaArea(double base, double altezza) {
        System.out.println("L'area del rettangolo è: " + base * altezza);
    }
}
