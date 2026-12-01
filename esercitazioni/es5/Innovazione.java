public class Innovazione extends Progetto {
    private int aziende;

    public Innovazione(int codice, String titolo, String coordinatore, String organizzazione, double importo,
            int aziende) {
        super(codice, titolo, coordinatore, organizzazione, importo);
        this.aziende = aziende;
    }

    public String toString() {
        return String.format("innovazione " + super.toString() + "%25s %25s %4d %.1f", "-", "-", aziende,
                importoMigliaia());
    }

}
