import java.io.*;
import java.util.*;

public class Gestione {
    public static void main(String[] args) {
        List<Veicolo> veicoli = new ArrayList<Veicolo>();

        // punto 4
        List<Cliente> clienti = new ArrayList<Cliente>();
        Map<Integer, Veicolo> codVeicolo = new HashMap<Integer, Veicolo>();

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

                    codVeicolo.put(codice, a);
                } else {
                    String categoria = br.readLine();
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int num_posti = Integer.parseInt(tok.nextToken());
                    boolean vano = Boolean.parseBoolean(tok.nextToken());
                    double costo = Double.parseDouble(br.readLine());

                    Veicolo f = new Furgone(codice, targa, modello, marca, costo, categoria, num_posti, vano);
                    veicoli.add(f);

                    codVeicolo.put(codice, f);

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

        // punto 4

        try {
            BufferedReader br = new BufferedReader(new FileReader("clienti.txt"));
            String line = br.readLine();

            while (line != null) {
                String nome = line; // Salva la riga corrente come nome
                Cliente c = new Cliente(nome);
                clienti.add(c);

                line = br.readLine(); // Ora line contiene i noleggi
                StringTokenizer tok = new StringTokenizer(line);

                while (tok.hasMoreTokens()) {

                    int cod_veicolo = Integer.parseInt(tok.nextToken());
                    int num_giorni = Integer.parseInt(tok.nextToken());

                    Veicolo v = codVeicolo.get(cod_veicolo);

                    Noleggio n = new Noleggio(v, num_giorni);
                    c.addNoleggio(n);

                }

                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Cliente c : clienti) {
            System.out.println(c);
        }

        // punto 5
        if (args.length > 0) {
            int cod = Integer.parseInt(args[0]);
            double totaleNoleggi = 0;

            for (Cliente c : clienti) {
                totaleNoleggi += c.totale(cod);
            }
            System.out.printf("%d %.1f%n", cod, totaleNoleggi);
        }

    }

}
