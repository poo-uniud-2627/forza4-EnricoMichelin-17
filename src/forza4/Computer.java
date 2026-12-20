package forza4;

import java.util.ArrayList;
import java.util.List;

/**
 * Un computer che sceglie una colonna (strategia). Non gioca: la mossa la fa il main, con gioca.
 */
public interface Computer {

    /**
     * requires: p non è null e la partita non è finita.
     * ensures: restituisce una colonna c con p.isValida(c); non cambia p.
     */
    int sceglieColonna(Forza4 p);

    /** Le colonne valide di p, da sinistra a destra: una lista nuova. */
    default List<Integer> colonneValide(Forza4 p) {
        List<Integer> valide = new ArrayList<>();
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (p.isValida(c)) valide.add(c);
        }
        return valide;
    }
}
