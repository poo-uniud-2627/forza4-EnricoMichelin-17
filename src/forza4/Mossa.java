package forza4;

/** Un disco giocato: il suo colore e la colonna in cui è stato messo. */
public record Mossa(Disco disco, int colonna) {

    @Override
    public String toString() {
        return disco + " in colonna " + colonna;
    }
}
