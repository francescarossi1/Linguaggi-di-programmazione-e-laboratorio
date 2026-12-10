import java.util.*;
import java.io.*;

public class Gestione {
    public static void main(String[] args) {
        List<Squadra> squadre = new ArrayList<Squadra>();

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
    }
}
