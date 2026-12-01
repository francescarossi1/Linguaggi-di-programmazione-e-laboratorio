import java.util.*;
import java.io.*;

public class Gestione {
    public static void main(String[] args) {
        List<Progetto> progetti = new ArrayList<Progetto>();

        List<Ricercatore> ricercatori = new ArrayList<Ricercatore>();
        Map<Integer, Progetto> codProgetto = new HashMap<Integer, Progetto>();

        Map<String, List<Ricercatore>> cognomeRicercatori = new HashMap<String, List<Ricercatore>>(); // punto 5
        try {
            BufferedReader br = new BufferedReader(new FileReader("progetti.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String titolo = br.readLine();
                String coordinatore = br.readLine();
                String organizzazione = br.readLine();

                if (tipo.equals("ricerca")) {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    String argomento = tok.nextToken();
                    int num_partner = Integer.parseInt(tok.nextToken());
                    double importo = Double.parseDouble(br.readLine());

                    Progetto r = new Ricerca(codice, titolo, coordinatore, organizzazione, importo, argomento,
                            num_partner);
                    progetti.add(r);

                    codProgetto.put(codice, r);
                } else {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int aziende = Integer.parseInt(tok.nextToken());
                    double importo = Double.parseDouble(tok.nextToken());

                    Progetto i = new Innovazione(codice, titolo, coordinatore, organizzazione, importo, aziende);
                    progetti.add(i);

                    codProgetto.put(codice, i);

                }
                line = br.readLine();

            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(
                "tipo, titolo, codice, coordinatore, organizzazione, argomento,partner, aziende, importo totale in migliaia di euro");

        for (Progetto p : progetti) {
            System.out.println(p);
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("ricercatori.txt"));
            String line = br.readLine();

            while (line != null) {
                String nome = line;
                String cognome = br.readLine();

                Ricercatore r = new Ricercatore(nome, cognome);
                ricercatori.add(r);

                // punto 5 con map
                // Aggiungo il ricercatore alla lista associata al suo cognome
                List<Ricercatore> lista = cognomeRicercatori.get(cognome);
                if (lista == null) {
                    lista = new ArrayList<Ricercatore>();
                    cognomeRicercatori.put(cognome, lista);
                }
                lista.add(r);

                line = br.readLine();

                while (line != null && !line.equals("")) {
                    StringTokenizer tok = new StringTokenizer(line);
                    int codice_progetto = Integer.parseInt(tok.nextToken());
                    double impegno_orario = Double.parseDouble(tok.nextToken());

                    Progetto p = codProgetto.get(codice_progetto);

                    Impegno i = new Impegno(p, impegno_orario);
                    r.addProgetto(i);

                    line = br.readLine();
                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Ricercatore r : ricercatori) {
            System.out.println(r);
        }

        // punto 5
        /*
         * String cognomeCercato = args[0];
         * 
         * for (Ricercatore r : ricercatori) {
         * if (r.getCognome().equals(cognomeCercato)) {
         * Impegno max = r.getImpegnoMax();
         * System.out.println(
         * r.getNome() + " " + r.getCognome() + " " + max.getOre() + " " +
         * max.getProgetto().getTitolo());
         * }
         * }
         */

        if (args.length > 0) {
            List<Ricercatore> trovati = cognomeRicercatori.get(args[0]);
            if (trovati != null) {
                for (Ricercatore r : trovati) {
                    Impegno max = r.getImpegnoMax();
                    if (max != null) {
                        System.out.println(r.getNome() + " " + r.getCognome() + " " + max.getOre() + " "
                                + max.getProgetto().getTitolo());
                    }
                }
            }
        }
    }
}
