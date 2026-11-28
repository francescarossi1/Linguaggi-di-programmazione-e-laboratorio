public class Veicolo {
    protected int codice;
    protected String targa;
    protected String modello;
    protected String marca;
    protected double costo;

    public Veicolo(int codice, String targa, String modello, String marca, double costo) {
        this.codice = codice;
        this.targa = targa;
        this.modello = modello;
        this.marca = marca;
        this.costo = costo;
    }

    public String toString() {
        return String.format("%20s %4d %20s %20s %4.2f", targa, codice, modello, marca, costo);
    }
}