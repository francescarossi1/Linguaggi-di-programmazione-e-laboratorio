<<<<<<< HEAD
public class Dipendente {
    int codice;
    String nome;
    double costo_orario;

    public Dipendente(int codice, String nome, double costo_orario) {
=======
public class Dipendente
{
    protected int codice;
    protected String nome;
    protected double costo_orario;

    public Dipendente(int codice, String nome, double costo_orario)
    {
>>>>>>> 2221663e12a322b8ae308a2bfa22aca39dbbb730
        this.codice = codice;
        this.nome = nome;
        this.costo_orario = costo_orario;
    }

<<<<<<< HEAD
    public double getCosto() {
        return costo_orario;
    }

    @Override
    public String toString() {
        return String.format("%20s %4d", nome, codice);
=======
    public double getCosto()
    {
        return costo_orario;
    }

    public String getNome()
    {
        return nome;
    }

    @Override 
    public String toString()
    {
        return String.format("%-5d %-20s", codice, nome);
>>>>>>> 2221663e12a322b8ae308a2bfa22aca39dbbb730
    }
}