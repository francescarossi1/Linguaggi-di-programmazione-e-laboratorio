public class Caravan extends Veicolo {
    private int potenza;

    public Caravan(int codice, String marca, float lunghezza, float larghezza, int posti_letto, float costo_giornaliero,
            int potenza) {
        super(codice, marca, lunghezza, larghezza, posti_letto, costo_giornaliero);
        this.potenza = potenza;
    }

    public String toString() {
        return String.format("Caravan " + super.toString()
                + String.format("%20s %20s %6d %.1f", "-", "-", potenza, costo_giornaliero));
    }
}
