package forza4;

import java.util.Random;

/**
 * Decoratore: gioca come il computer base, ma una volta su cinque sceglie una colonna valida a caso.
 */
public class Distratto implements Computer {
    private final Computer base;
    private final Computer aCaso;
    private final Random random;

    public Distratto(Computer base) {
        this(base, new Random());
    }

    public Distratto(Computer base, Random random) {
        if (base == null || random == null) throw new IllegalArgumentException("base e random non possono essere null");
        this.base = base;
        this.random = random;
        this.aCaso = new ACaso(random);
    }

    @Override
    public int sceglieColonna(Forza4 p) {
        if (random.nextInt(5) == 0) return aCaso.sceglieColonna(p);
        return base.sceglieColonna(p);
    }

    @Override
    public String toString() {
        return base + ", distratto";
    }
}
