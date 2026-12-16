public class Articolo {
    protected int codice;
    protected String marca;
    protected String modello;
    protected float prezzo;
    protected int sconto;



    public Articolo(int codice, String marca, String modello, float prezzo, int sconto) {
        this.codice = codice;
        this.marca = marca;
        this.modello = modello;
        this.prezzo = prezzo;
        this.sconto = sconto;
    }

    public float getPrezzo() {
        return prezzo;
    }

    public String toString() {
        return String.format("%4d, %20s %20s ", codice, marca, modello);
    }
}
