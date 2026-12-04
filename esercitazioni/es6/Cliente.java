import java.util.*;

public class Cliente {
    private int codice;
    private String nome;
    private String cognome;
    private String indirizzo;
    private List<Prenotazione> prenotazioni;

    public Cliente(int codice, String nome, String cognome, String indirizzo) {
        this.codice = codice;
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        prenotazioni = new ArrayList<Prenotazione>();
    }

    public void addPrenotazione(Prenotazione p) {
        prenotazioni.add(p);
    }

    public String toString() {
        return String.format("%4d %20s %20s %20s %s", codice, cognome, nome, indirizzo, prenotazioni);
    }
}
