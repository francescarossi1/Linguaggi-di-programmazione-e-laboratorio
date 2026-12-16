import java.util.*;

public class Negozio {
    int codice;
    String nome;
    String indirizzo;
    List<Magazzino> magazzini;

    public Negozio(int codice, String nome, String indirizzo) {
        this.codice = codice;
        this.nome = nome;
        this.indirizzo = indirizzo;
        magazzini = new ArrayList<Magazzino>();
    }

    public int numOggetti()
    {
        int q=0;
        for(Magazzino m: magazzini)
        {
            q+=m.getQuantita();
        }
        return q;
    }
 

    public void addNegozio(Magazzino m) {
        magazzini.add(m);
    }

    public String toString() {
        return String.format("%4d %20s %20s %4d %s", codice, nome, indirizzo, numOggetti(), magazzini);
    }
}
