import java.util.*;

public class Ricercatore {
    private String nome;
    private String cognome;
    public List<Impegno> impegni;

    public Ricercatore(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        impegni = new ArrayList<Impegno>();
    }

    public void addProgetto(Impegno i) {
        impegni.add(i);
    }

    public double totale() {
        double tot = 0;
        for (Impegno i : impegni) {
            tot += i.getOre(); // senza il costo
        }

        return tot;
    }

    // punto 5
    public String getCognome() {
        return cognome;
    }

    public String getNome() {
        return nome;
    }

    public Impegno getImpegnoMax() {
        if (impegni.isEmpty()) {
            return null;
        }

        Impegno max = impegni.get(0);
        for (Impegno i : impegni) {
            if (i.getOre() > max.getOre()) {
                max = i;
            }
        }

        return max;
    }

    public String toString() {
        return String.format("%20s %20s %.1f %4d %40s", nome, cognome, totale(), impegni.size(), impegni);
    }
}
