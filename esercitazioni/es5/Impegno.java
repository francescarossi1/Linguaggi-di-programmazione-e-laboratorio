public class Impegno {
    Progetto p;
    double orario;

    public Impegno(Progetto p, double orario) {
        this.p = p;
        this.orario = orario;
    }

    public Progetto getProgetto() {
        return p;
    }

    public double getOre() {
        return orario;
    }

    public String toString() {
        return String.format("(" + p.getCodice() + "," + getOre() + ")");
    }
}
