public class Squadra {
    protected int codice;
    protected String nome;
    protected int n_partite_vinte;
    protected int n_partite_perse;


    public Squadra(int codice, String nome, int n_partite_vinte, int n_partite_perse) {
        this.codice = codice;
        this.nome = nome;
        this.n_partite_vinte = n_partite_vinte;
        this.n_partite_perse = n_partite_perse;

    }

    public String toString() {
        return String.format("%20s %4d %4d %4d", nome, codice, n_partite_vinte, n_partite_perse);
    }
}