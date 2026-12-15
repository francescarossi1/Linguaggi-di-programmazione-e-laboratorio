import java.util.*;
import java.io.*;

public class Gestione {
    public static void main(String[] args) {
        List<Progetto> progetti = new ArrayList<Progetto>();

        List<Ricercatore> ricercatori = new ArrayList<Ricercatore>();
        Map<Integer, Progetto> codProgetto = new HashMap<Integer, Progetto>();

        Map<String, Ricercatore> cognomeRicercatore = new HashMap<String, Ricercatore>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("progetti.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String titolo = br.readLine();
                String tipo = tok.nextToken();
                String coordinatore = br.readLine();
                String organizzatore = br.readLine();

                if (tipo.equals("ricerca")) {
                    line = br.readLine();
                    tok = new StringTokenizer(line);

                    String argomento = tok.nextToken();
                    int num_partner = Integer.parseInt(tok.nextToken());
                    double importo = Double.parseDouble(br.readLine());

                    Progetto r = new Ricerca(codice, titolo, coordinatore, organizzatore, importo, argomento,
                            num_partner);
                    progetti.add(r);

                    codProgetto.put(codice, r);

                } else {

                    line = br.readLine();
                    tok = new StringTokenizer(line);

                    int num_aziende = Integer.parseInt(tok.nextToken());
                    double importo = Double.parseDouble(tok.nextToken());

                    Progetto i = new Innovazione(codice, titolo, coordinatore, organizzatore, importo, num_aziende);
                    progetti.add(i);

                    codProgetto.put(codice, i);
                }

                line = br.readLine();

            }

            br.close();

        } catch (Exception e) {
            e.getMessage();
        }

        for (Progetto p : progetti) {
            System.out.println(p);
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("ricercatori.txt"));
            String line = br.readLine();

            while (line != null) {
                String nome = line;
                String cognome = br.readLine();

                Ricercatore ric = new Ricercatore(nome, cognome);
                ricercatori.add(ric);

                cognomeRicercatore.put(cognome, ric);

                line = br.readLine();
                while (line != null && !line.equals("")) {
                    StringTokenizer tok = new StringTokenizer(line);
                    int codice_progetto = Integer.parseInt(tok.nextToken());
                    double impegno_orario = Double.parseDouble(tok.nextToken());

                    Progetto p = codProgetto.get(codice_progetto);
                    ric.addPartecipazione(new Partecipazione(p, impegno_orario));

                    line = br.readLine();
                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            e.getMessage();
        }

        for (Ricercatore r : ricercatori) {
            System.out.println(r);
        }

        String cognome_ricercato = args[0];
        

        for (Ricercatore r: ricercatori)
        {
            if(r.getCognome().equals(cognome_ricercato))
            {
                Partecipazione max=r.getPartecipazioneMax();
                System.out.println(r.getNome()+ " "+r.getCognome()+" "+max.getImpegnoOrario()+ " "+max.getProgettoo().getTitolo());
            }
        }

        System.out.println();
    }
}
