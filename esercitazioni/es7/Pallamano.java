public class Pallamano extends Squadra {
    private double n_reti_medio;

    public Pallamano(int codice, String nome, int n_partite_vinte, int n_partite_perse,
            double n_reti_medio) {
        super(codice, nome, n_partite_vinte, n_partite_perse);
        this.n_reti_medio = n_reti_medio;
    }

    public String toString() {
        return super.toString() + String.format("%20s %20s %4.1f %20s", "-", "-", n_reti_medio, "pallamano");
    }

}
