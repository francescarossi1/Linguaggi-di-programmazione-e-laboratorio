public class Ricerca extends Progetto {
    private String argomento;
    private int num_partner;

    public Ricerca(int codice, String titolo, String coordinatore, String organizzazione, double importo,
            String argomento, int num_partner) {
        super(codice, titolo, coordinatore, organizzazione, importo);
        this.argomento = argomento;
        this.num_partner = num_partner;
    }

    public String toString() {
        return String.format("ricerca " + super.toString() + "%25s %4d %25s %.1f", argomento, num_partner, "-",
                importoMigliaia());
    }

}
