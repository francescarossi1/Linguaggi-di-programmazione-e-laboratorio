public class Hockey extends Squadra {
    protected double n_medio_goal;
    private double n_falli_medio;

    public Hockey(int codice, String nome, int n_partite_vinte, int n_partite_perse, double n_medio_goal,
            double n_falli_medio) {
        super(codice, nome, n_partite_vinte, n_partite_perse);
        this.n_medio_goal=n_medio_goal;
        this.n_falli_medio = n_falli_medio;
    }

    public String toString() {
        return super.toString() + String.format("%4.1f %4.1f %20s %20s", n_medio_goal, n_falli_medio, "-", "hockey");
    }
}
