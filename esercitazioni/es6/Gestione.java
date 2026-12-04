import java.io.*;
import java.util.*;

public class Gestione {
    public static void main(String[] args) {

        List<Veicolo> veicoli = new ArrayList<Veicolo>();

        List<Cliente> clienti = new ArrayList<Cliente>();

        Map<Integer, Veicolo> codVeicolo = new HashMap<Integer, Veicolo>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("veicoli.txt"));
            String line = br.readLine();

            while (line != null) {
                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String marca = br.readLine();

                if (tipo.equals("roulotte")) {
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    int peso = Integer.parseInt(tok.nextToken());
                    float lunghezza = Float.parseFloat(tok.nextToken());
                    float larghezza = Float.parseFloat(tok.nextToken());
                    int posti_letto = Integer.parseInt(tok.nextToken());
                    line = br.readLine();
                    tok = new StringTokenizer(line);
                    String veranda = tok.nextToken();
                    float costo_giornaliero = Float.parseFloat(tok.nextToken());

                    Veicolo r = new Roulotte(codice, marca, lunghezza, larghezza, posti_letto, costo_giornaliero, peso,
                            veranda);
                    veicoli.add(r);
                    line = br.readLine();

                    codVeicolo.put(codice, r);

                } else {
                    line = br.readLine();
                    tok = new StringTokenizer(line);

                    float larghezza = Float.parseFloat(tok.nextToken());
                    float lunghezza = Float.parseFloat(tok.nextToken());
                    int potenza = Integer.parseInt(tok.nextToken());
                    int posti_letto = Integer.parseInt(tok.nextToken());
                    float costo_giornaliero = Float.parseFloat(tok.nextToken());
                    Veicolo c = new Caravan(codice, marca, lunghezza, larghezza, posti_letto, costo_giornaliero,
                            potenza);
                    veicoli.add(c);
                    line = br.readLine();

                    codVeicolo.put(codice, c);

                }
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("tipo, codice, marca, larghezza, lunghezza, posti letto, peso, veranda, potenza, costo");
        for (Veicolo v : veicoli) {
            System.out.println(v);
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("clienti.txt"));
            String line = br.readLine();
            while (line != null) {
                int codice = Integer.parseInt(line);
                String nome = br.readLine();
                String cognome = br.readLine();
                String indirizzo = br.readLine();

                Cliente c = new Cliente(codice, nome, cognome, indirizzo);
                clienti.add(c);

                line = br.readLine();

                while (line != null && !line.equals("")) { // cosi va
                    StringTokenizer tok = new StringTokenizer(line);

                    int codice_veicolo = Integer.parseInt(tok.nextToken());
                    int num_giorni = Integer.parseInt(tok.nextToken());

                    codVeicolo.get(codice_veicolo);

                    Prenotazione p = new Prenotazione(codice_veicolo, num_giorni);
                    c.addPrenotazione(p);
                    line = br.readLine();

                    // punto 5
                    Veicolo veic = codVeicolo.get(codice_veicolo);
                    veic.addPrenotazione(num_giorni);

                }
                line = br.readLine();
            }
            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("codice, cognome, nome, indirizzo, prenotazioni");
        for (Cliente c : clienti) {
            System.out.println(c);
        }

        System.out.println("codice, incasso");
        for (Veicolo v : veicoli) {
            System.out.println(String.format("%4d %s", v.codice, codVeicolo.get(v.codice).incasso()));
        }

    }

}
