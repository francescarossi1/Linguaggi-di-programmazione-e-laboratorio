import java.util.*;

public class Cliente {
    private String nome;

    private List<Noleggio> noleggi;

    public Cliente(String nome) {
        this.nome = nome;
        noleggi = new ArrayList<Noleggio>();
    }

    public double totale() {
        double tot = 0;
        for (Noleggio n : noleggi) {
            Veicolo v = n.getVeicolo();
            tot += n.getNumGiorni() * v.getCosto();
        }
        return tot;
    }

    // per punto 5
    public double totale(int cod) {
        double tot = 0;
        for (Noleggio n : noleggi) {
            Veicolo v = n.getVeicolo();
            if (v.getCodice() == cod) {
                tot += n.getNumGiorni() * v.getCosto();
            }
        }
        return tot;
    }

    public void addNoleggio(Noleggio n) {
        noleggi.add(n);
    }

    public String toString() {
        return String.format("%40s %10.2f %4d %50s", nome, totale(), noleggi.size(), noleggi);
    }
}
