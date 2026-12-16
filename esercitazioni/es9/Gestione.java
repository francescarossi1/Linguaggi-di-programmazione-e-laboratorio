import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class Gestione {
    public static void main(String[] args) {
        List<Articolo> articoli = new ArrayList<Articolo>();

        List<Negozio> negozi = new ArrayList<Negozio>();
        Map<Integer, Articolo> codArticolo = new HashMap<Integer, Articolo>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("articoli.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String marca = br.readLine();
                String modello = br.readLine();

                if (tipo.equals("pallone")) {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    String taglia = tok.nextToken();
                    float prezzo = Float.parseFloat(tok.nextToken());
                    int sconto = Integer.parseInt(tok.nextToken());

                    line = br.readLine();
                    Articolo p = new Pallone(codice, marca, modello, prezzo, sconto, taglia);
                    articoli.add(p);

                    codArticolo.put(codice, p);
                } else {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int peso = Integer.parseInt(tok.nextToken());
                    float prezzo = Float.parseFloat(tok.nextToken());
                    int sconto = Integer.parseInt(tok.nextToken());

                    line = br.readLine();
                    Articolo r = new Racchetta(codice, marca, modello, prezzo, sconto, peso);
                    articoli.add(r);

                    codArticolo.put(codice, r);
                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            e.getMessage();
        }

        System.out.println("Elenco Articoli: ");
        System.out.println("tipo, codice, marca, modello, taglia, peso, prezzo, sconto");
        for (Articolo a : articoli) {
            System.out.println(a);

        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("negozi.txt"));
            String line = br.readLine();

            while (line != null) {

                int codice = Integer.parseInt(line);
                String nome = br.readLine();
                String indirizzo = br.readLine();

                Negozio n = new Negozio(codice, nome, indirizzo);
                negozi.add(n);

                line = br.readLine();
                if (line != null) {
                    StringTokenizer tok = new StringTokenizer(line);
                    while (tok.hasMoreTokens()) {
                        int codice_articolo = Integer.parseInt(tok.nextToken());
                        int quantita = Integer.parseInt(tok.nextToken());

                        Magazzino m = new Magazzino(codice_articolo, quantita);
                        n.addNegozio(m);

                    }
                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            e.getMessage();
        }

        System.out.println("Elenco Negozi: ");
        System.out.println("Codice Nome Indirizzo Numero oggetti Magazzino");
        for (Negozio n : negozi) {
            System.out.println(n);

        }

        // punto 5
        int cod = Integer.parseInt(args[0]);
        Articolo art = codArticolo.get(cod);

        int sommaQuantita = 0;
        for (Negozio n : negozi) {
            for (Magazzino m : n.magazzini) {
                if (m.getCodice_articolo() == cod) {
                    sommaQuantita += m.getQuantita();
                }
            }
        }

        float tot;
        tot = sommaQuantita * art.getPrezzo();

        System.out.println(
                codArticolo.get(cod).marca + " " + codArticolo.get(cod).modello + " " + tot);
    }
}
