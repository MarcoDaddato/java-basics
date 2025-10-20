package OOP.Ereditarietà2;

import java.util.Scanner;

public class Forma {
    private double base;
    private double altezza;

    public Forma(double lato, double altezza){
        setBase(base);
        setAltezza(altezza);
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltezza() {
        return altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public void calcolaArea(double base, double altezza){
        System.out.println("L'area della forma è: " + base*altezza/2);
    }
}
