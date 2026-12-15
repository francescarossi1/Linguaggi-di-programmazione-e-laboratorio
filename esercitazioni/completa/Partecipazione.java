public class Partecipazione {
    private Progetto p;
    private double impegno_orario;

    public Partecipazione(Progetto p, double impegno_orario) {
        this.p=p;
        this.impegno_orario = impegno_orario;
    }

    public Progetto getProgettoo() {
        return p;
    }

    public double getImpegnoOrario() {
        return impegno_orario;
    }

    public String toString() {
        return "(" + p.getCodice() + "," + impegno_orario + ")";
    }

}
