package forza4;

/** Sceglie sempre la prima colonna valida da sinistra. */
public class PrimaValida implements Computer {

    @Override
    public int sceglieColonna(Forza4 p) {
        return colonneValide(p).get(0);
    }

    @Override
    public String toString() {
        return "prima colonna valida";
    }
}
