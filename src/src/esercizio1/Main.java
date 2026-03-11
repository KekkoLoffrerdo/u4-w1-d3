package esercizio1;

public class Main {
    public static void main(String[] args) {
        Rettangolo r1 = new Rettangolo(5.0, 10.0);
        Rettangolo r2 = new Rettangolo(3.0, 4.0);

        System.out.println(" stampaRettangolo ");

        stampaRettangolo(r1);

        System.out.println("stampaDueRettangoli");
        stampaDueRettangoli(r1, r2);
    }
    public static void stampaRettangolo(Rettangolo r) {
        System.out.println("L'area del rettangolo è: " + r.calcolaArea());
        System.out.println("Il perimetro del rettangolo è: " + r.calcolaPerimetro());
    }

    public static void stampaDueRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("Rettangolo 1 -> Area: " + r1.calcolaArea() + ", Perimetro: " + r1.calcolaPerimetro());
        System.out.println("Rettangolo 2 -> Area: " + r2.calcolaArea() + ", Perimetro: " + r2.calcolaPerimetro());
        double sommaAree = r1.calcolaArea() + r2.calcolaArea();
        double sommaPerimetri = r1.calcolaPerimetro() + r2.calcolaPerimetro();
        System.out.println("La somma delle aree è: " + sommaAree);
        System.out.println("La somma dei perimetri è: " + sommaPerimetri);
    }
}

class Rettangolo {
    private double altezza;
    private double larghezza;

    public Rettangolo(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    public double getAltezza() {
        return this.altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public double getLarghezza() {
        return this.larghezza;
    }

    public void setLarghezza(double larghezza) {
        this.larghezza = larghezza;
    }

    public double calcolaArea() {
        return this.altezza * this.larghezza;
    }

    public double calcolaPerimetro() {
        return (this.altezza + this.larghezza) * 2;
    }
}
