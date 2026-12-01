import java.io.*; 
import java.util.*;
public class Gestione{
    public void main(String [] args)
    {
        List<Locale> locali=new ArrayList<>();
       // List<Menu> menu=new ArrayList<>();

        try{

            BufferedReader br=new BufferedReader(new FileReader("ristorante.txt"));
            String line=br.readLine();


            while(line!=null)
            {
                StringTokenizer tok=new StringTokenizer(line);
                int codice=Integer.parseInt(tok.nextToken());
                String tipo=tok.nextToken();
                String nome=br.readLine();
                if (tipo.equals("pub"))
                {
                    line=br.readLine();
                    tok=new StringTokenizer(line);
                    int num_dip=Integer.parseInt(tok.nextToken());
                    int n_tavoli=Integer.parseInt(tok.nextToken());

                    Locale p=new Pub(codice, nome, num_dip, n_tavoli);
                    locali.add(p);
                    
                }else{
                     line=br.readLine();
                    tok=new StringTokenizer(line);
                    int n_posti=Integer.parseInt(tok.nextToken());
                    int n_metri_quadri=Integer.parseInt(tok.nextToken());
                    boolean bagno=Boolean.parseBoolean(tok.nextToken());

                    Locale o=new Osteria(codice, nome, n_posti, n_metri_quadri, bagno);
                    locali.add(o);




                }
                line=br.readLine();


            }
            br.close();

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        for(Locale l:locali)
        {
            System.out.println(l);
        }

    }
}