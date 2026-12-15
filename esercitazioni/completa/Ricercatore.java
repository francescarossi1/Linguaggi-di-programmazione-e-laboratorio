import java.util.*;

public class Ricercatore {
    private String nome;
    private String cognome;
    List<Partecipazione> partecipazioni;

    public Ricercatore(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        partecipazioni = new LinkedList<Partecipazione>();
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public Partecipazione getPartecipazioneMax() {
        if (partecipazioni.isEmpty()) {
            return null;
        }

        Partecipazione max = partecipazioni.get(0);
        for (Partecipazione p : partecipazioni) {
            if (p.getImpegnoOrario() > max.getImpegnoOrario()) {
                max = p;
            }
        }
        return max;
    }

    public double totale() {
        double tot = 0;
        for (Partecipazione p : partecipazioni) {

            tot += p.getImpegnoOrario();
        }
        return tot;
    }

    public void addPartecipazione(Partecipazione p) {
        partecipazioni.add(p);
    }

    public String toString() {
        return String.format("%20s %20s %.1f %4d %s", nome, cognome, totale(), partecipazioni.size(), partecipazioni);
    }
}
