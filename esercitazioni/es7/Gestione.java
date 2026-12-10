import java.util.*;
import java.io.*;

public class Gestione {
    public static void main(String[] args) {
        List<Squadra> squadre = new ArrayList<Squadra>();

        List<Giocatore> giocatori = new ArrayList<Giocatore>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("squadre.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String nome = br.readLine();

                line = br.readLine();
                tok = new StringTokenizer(line);
                int n_partite_vinte = Integer.parseInt(tok.nextToken());
                int n_partite_perse = Integer.parseInt(tok.nextToken());

                if (tipo.equals("hockey")) {

                    double n_medio_goal = Double.parseDouble(tok.nextToken());
                    double n_falli_medio = Double.parseDouble(tok.nextToken());

                    Hockey h = new Hockey(codice, nome, n_partite_vinte, n_partite_perse, n_medio_goal, n_falli_medio);
                    squadre.add(h);
                    line = br.readLine();

                } else {

                    double n_reti_medio = Double.parseDouble(tok.nextToken());

                    Pallamano p = new Pallamano(codice, nome, n_partite_vinte, n_partite_perse,
                            n_reti_medio);
                    squadre.add(p);
                    line = br.readLine();
                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Squadra s : squadre) {
            System.out.println(s);
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("giocatori.txt"));
            String line = br.readLine();

            while (line != null) {

                int codice = Integer.parseInt(line);
                String cognome = br.readLine();
                String nome = br.readLine();

                line = br.readLine();
                StringTokenizer tok = new StringTokenizer(line);
                int eta = Integer.parseInt(tok.nextToken());
                int numero_maglia = Integer.parseInt(tok.nextToken());
                String ruolo = tok.nextToken();
                boolean titolare = Boolean.parseBoolean(tok.nextToken());

                Giocatore g = new Giocatore(codice, cognome, nome, eta, numero_maglia, ruolo, titolare);
                giocatori.add(g);

                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Giocatore g : giocatori) {
            System.out.println(g);
        }

        // punto 5 

        int somma_hockey=0; 
        int count_hockey=0;
        double media_hockey;
        for (Squadra s : squadre) {
            if (s instanceof Hockey h) {
                somma_hockey+=h.n_partite_vinte;
                count_hockey++;
            }
        }
        media_hockey=(double)somma_hockey/count_hockey;

        int somma_pallamano=0; 
        int count_pallamano=0;
        double media_pallamano;
        for (Squadra s : squadre) {
            if (s instanceof Pallamano p) {
                somma_pallamano+=p.n_partite_vinte;
                count_pallamano++;
            }
        }
        media_pallamano=(double)somma_pallamano/count_pallamano;

        System.out.println("media partite vinte per hockey "+media_hockey+" e pallamano "+media_pallamano);

    }
}
