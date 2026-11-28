import java.util.*;

public class Cliente {
    private String nome; 
    
    private List<Noleggio> noleggi; 

    public Cliente(String nome)
    {
        noleggi=new ArrayList<Noleggio>();
    }

    public void addNoleggio(Noleggio n){
        noleggi.add(n);
    }

    public String toString(){
        return String.format("");
    }
}
