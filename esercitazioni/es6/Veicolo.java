public class Veicolo {
    protected int codice;
    protected String marca;
    protected float lunghezza;
    protected float larghezza;
    protected int posti_letto;
    protected float costo_giornaliero;

    // punto 5
    private int giorni_totali;

    public Veicolo(int codice, String marca, float lunghezza, float larghezza, int posti_letto,
            float costo_giornaliero) {
        this.codice = codice;
        this.marca = marca;
        this.lunghezza = lunghezza;
        this.larghezza = larghezza;
        this.posti_letto = posti_letto;
        this.costo_giornaliero = costo_giornaliero;
    }

    // punto 5
    public void addPrenotazione(int giorni) {
        this.giorni_totali += giorni;
    }

    public float incasso() {
        return giorni_totali * costo_giornaliero;
    }

    public String toString() {
        return String.format("%4d %20s %.1f %.1f %6d", codice, marca, larghezza, lunghezza, posti_letto);
    }
}
