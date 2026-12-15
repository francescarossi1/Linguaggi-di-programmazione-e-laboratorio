public class Ricerca extends Progetto {
    private String argomento;
    private int num_partner;

    public Ricerca(int codice, String titolo, String coordinatore, String organizzatore, double importo_totale,
            String argomento, int num_partner) {
        super(codice, titolo, coordinatore, organizzatore, importo_totale);
        this.argomento = argomento;
        this.num_partner = num_partner;
    }

    public String toString() {
        return String
                .format("Ricerca " + super.toString() + String.format("%20s %4d %20s %.1f", argomento, num_partner, "-", getImportoTotale()));
    }
}
