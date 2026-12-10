public class Giocatore {
    private int codice; 
    private String cognome; 
    private String nome; 
    private int eta; 
    private int numero_maglia; 
    private String ruolo; 
    private boolean titolare; 


    public Giocatore(int codice, String cognome, String nome, int eta, int numero_maglia, String ruolo, boolean titolare)
    {
        this.codice=codice; 
        this.cognome=cognome; 
        this.nome=nome; 
        this.eta=eta; 
        this.numero_maglia=numero_maglia; 
        this.ruolo=ruolo; 
        this.titolare=titolare;
    }

    public String toString(){
        return String.format("%20s %20s %4d %4d %20s %4b ", nome, cognome, eta, numero_maglia, ruolo, titolare);
    }
}
