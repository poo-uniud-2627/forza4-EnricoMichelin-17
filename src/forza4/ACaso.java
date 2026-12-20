package forza4;

import java.util.List;
import java.util.Random;

/** Sceglie una colonna valida a caso. */
public class ACaso implements Computer {
    private final Random random;

    public ACaso() {
        this(new Random());
    }

    /** Con un Random dato da fuori (ad esempio new Random(42) nei test, per avere sempre le stesse scelte). */
    public ACaso(Random random) {
        if (random == null) throw new IllegalArgumentException("random non può essere null");
        this.random = random;
    }

    @Override
    public int sceglieColonna(Forza4 p) {
        List<Integer> valide = colonneValide(p);
        return valide.get(random.nextInt(valide.size()));
    }

    @Override
    public String toString() {
        return "colonna a caso";
    }
}
