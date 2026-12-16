public class Pallone extends Articolo {
    private String taglia;

    public Pallone(int codice, String marca, String modello, float prezzo, int sconto, String taglia) {
        super(codice, marca, modello, prezzo, sconto);
        this.taglia = taglia;
    }

    @Override
    public String toString() {
        return String.format("Pallone %s %20s %20s %.2f %4d%%", super.toString(), taglia, "-", prezzo, sconto);
    }
}
