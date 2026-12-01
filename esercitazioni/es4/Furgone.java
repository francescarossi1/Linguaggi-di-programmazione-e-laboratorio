public class Furgone extends Veicolo{
    private String categoria; 
    private int num_posti; 
    private boolean vano;

    public Furgone(int codice, String targa, String modello, String marca, double costo,String categoria, int num_posti, boolean vano)
    {
        super(codice, targa, modello, marca, costo); 
       this.categoria=categoria; 
       this.num_posti=num_posti; 
       this.vano=vano; 
    }

    public String toString(){
        return String.format("Furgone ")+super.toString()+String.format("%4s %6s %20s %4d %4b", "-","-",categoria, num_posti, vano);
    }
}
