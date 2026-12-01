public class Auto extends Veicolo{
    private int cilindrata; 
    private double bagagliaio; 

    public Auto(int codice, String targa, String modello, String marca, double costo, int cilindrata, double bagagliaio)
    {
        super(codice, targa, modello, marca, costo); 
        this.cilindrata=cilindrata; 
        this.bagagliaio=bagagliaio;
    }

    public String toString(){
        return String.format("Auto ")+super.toString()+String.format("%4d %4.2f %20s %4s %4s",cilindrata, bagagliaio, "-", "-", "-");
    }
}