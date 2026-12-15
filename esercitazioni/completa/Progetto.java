public class Progetto {
    protected int codice;
    protected String titolo;
    protected String coordinatore;
    protected String organizzatore;
    protected double importo_totale;

    public Progetto(int codice, String titolo, String coordinatore, String organizzatore, double importo_totale) {
        this.codice = codice;
        this.titolo = titolo;
        this.coordinatore = coordinatore;
        this.organizzatore = organizzatore;
        this.importo_totale = importo_totale;
    }

    public int getCodice() {
        return codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public double getImportoTotale() {
        return importo_totale * 1000;
    }

    public String toString() {
        return String.format("%20s %4d %20s %20s", titolo, codice, coordinatore, organizzatore);
    }
}
