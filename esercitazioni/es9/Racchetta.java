public class Racchetta extends Articolo {
    private int peso;

    public Racchetta(int codice, String marca, String modello, float prezzo, int sconto, int peso) {
        super(codice, marca, modello, prezzo, sconto);
        this.peso = peso;
    }

    public String toString() {
        return String.format("Racchetta %s %20s %4d %.2f %4d%% ", super.toString(), "-", peso, prezzo, sconto);
    }

}
