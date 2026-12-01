public class Noleggio{
    private Veicolo veicolo;
    private int num_giorni; 

    public Noleggio(Veicolo veicolo, int num_giorni)
    {
        this.veicolo=veicolo; 
        this.num_giorni=num_giorni; 
    }

    public Veicolo getVeicolo(){
        return veicolo; 
    }

    public int getNumGiorni(){
        return num_giorni;
    }

    public String toString(){
        return String.format ("("+veicolo.getTarga()+","+num_giorni+")");
    }


}