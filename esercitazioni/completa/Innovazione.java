public class Innovazione extends Progetto {
    private int num_aziende;

    public Innovazione(int codice, String titolo, String coordinatore, String organizzatore, double importo_totale,
            int num_aziende) {
        super(codice, titolo, coordinatore, organizzatore, importo_totale);
        this.num_aziende = num_aziende;
    }

    public String toString() {
        return String
                .format("Innovazione " + super.toString() + String.format("%20s %20s %4d %.1f", "-", "-", num_aziende, getImportoTotale()));
    }
}
