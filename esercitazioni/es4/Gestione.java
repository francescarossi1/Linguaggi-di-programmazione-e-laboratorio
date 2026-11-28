import java.io.*;
import java.nio.Buffer;
import java.util.*;

public class Gestione {
    public static void main(String[] args) {
        List<Veicolo> veicoli = new ArrayList<Veicolo>();

        try {

            BufferedReader br = new BufferedReader(new FileReader("veicoli.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String targa = tok.nextToken();

                String modello = br.readLine();
                String marca = br.readLine();

                if (tipo.equals("auto")) {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int cilindrata = Integer.parseInt(tok.nextToken());
                    double bagagliaio = Double.parseDouble(tok.nextToken());
                    double costo = Double.parseDouble(br.readLine());

                    Veicolo a = new Auto(codice, targa, modello, marca, costo, cilindrata, bagagliaio);
                    veicoli.add(a);
                } else {                   
                    String categoria = br.readLine();
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int num_posti = Integer.parseInt(tok.nextToken());
                    boolean vano = Boolean.parseBoolean(tok.nextToken());
                    double costo = Double.parseDouble(br.readLine());

                    Veicolo f = new Furgone(codice, targa, modello, marca, costo, categoria, num_posti, vano);
                    veicoli.add(f);

                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Veicolo v : veicoli) {
            System.out.println(v);
        }

    }
}
