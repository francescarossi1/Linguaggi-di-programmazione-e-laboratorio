public class Progetto {
    protected int codice;
    protected String titolo;
    protected String coordinatore;
    protected String organizzazione;
    protected double importo;

    public Progetto(int codice, String titolo, String coordinatore, String organizzazione, double importo) {
        this.codice = codice;
        this.titolo = titolo;
        this.coordinatore = coordinatore;
        this.organizzazione = organizzazione;
        this.importo = importo;
    }

    public double importoMigliaia() {
        return importo * 1000;
    }

    // punto 4
    public int getCodice() {
        return codice;
    }

    public double getCosto() {
        return importo;
    }

    // punto 5
    public String getTitolo() {
        return titolo;
    }

    public String toString() {
        return String.format("%25s %4d %25s %25s", titolo, codice, coordinatore, organizzazione);
    }

}