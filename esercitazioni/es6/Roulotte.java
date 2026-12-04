public class Roulotte extends Veicolo {
    private int peso;
    private String veranda;

    public Roulotte(int codice, String marca, float lunghezza, float larghezza, int posti_letto,
            float costo_giornaliero, int peso, String veranda) {
        super(codice, marca, lunghezza, larghezza, posti_letto, costo_giornaliero);
        this.peso = peso;
        this.veranda = veranda;
    }

    public String toString() {
        return String.format("Roulotte " + super.toString()
                + String.format("%6d %20s %20s %.1f", peso, veranda, "-", costo_giornaliero));
    }
}
