public class Prenotazione {
    private int codice_veicolo;
    private int num_giorni;

    public Prenotazione(int codice_veicolo, int num_giorni) {
        this.codice_veicolo = codice_veicolo;
        this.num_giorni = num_giorni;
    }

    // punto 5
    public int getNumGiorni() {
        return num_giorni;
    }

    public String toString() {
        return "(" + codice_veicolo + ", " + num_giorni + ")";
    }
}
