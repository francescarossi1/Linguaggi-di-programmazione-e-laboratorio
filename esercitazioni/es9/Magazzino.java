public class Magazzino {
    private int codice_articolo;
    private int quantita;

    public Magazzino(int codice_articolo, int quantita) {
        this.codice_articolo = codice_articolo;
        this.quantita = quantita;
    }
    public int getCodice_articolo() {
        return codice_articolo;
    }

    public int getQuantita() {
        return quantita;
    }

    @Override
    public String toString() {
        return "(" + codice_articolo + "," + quantita + ")";
    }
}
