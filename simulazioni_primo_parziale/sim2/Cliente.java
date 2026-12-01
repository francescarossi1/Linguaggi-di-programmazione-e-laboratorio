<<<<<<< HEAD
import java.io.*;
import java.util.*;

public class Cliente {

	private int codice;
	private String nome;
	private List<Servizio> servizi;

public Cliente(int codice,String nome){
	this.codice=codice;
	this.nome=nome;
	this.servizi= new LinkedList<Servizio>();
}

public void addServizio(Dipendente dip, double ore)
{
	servizi.add(new Servizio(dip,ore));
}
public double getTot()
{
	double tot=0;
	for (Servizio s : servizi)
		tot=tot+s.getValore();
	return tot;

}
  public String toString()
  {
	  return codice + " " +nomeCognome+" "+getTot();
  }
=======
import java.util.LinkedList;
import java.util.List;

public class Cliente 
{
    int codice;
    String nome;
    List<Servizio> servizi;

    public Cliente(int codice, String nome)
    {
        this.codice = codice;
        this.nome = nome;
        servizi = new LinkedList<Servizio>();
    }

    public double totale()
    {
        double tot = 0;
        for(Servizio s : servizi)
        {
            Dipendente d = s.getDipendente();
            tot+=s.getOre()*d.getCosto();
        }
        return tot;
    }

    public void addServizio(Servizio s)
    {
        servizi.add(s);
    }

    @Override 
    public String toString()
    {
        return String.format("%4d %20s %6.2f", codice, nome, totale());
    }
>>>>>>> 2221663e12a322b8ae308a2bfa22aca39dbbb730
}
