// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaConRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che lascia il disco in alto, o non lo appoggia sopra quello che c'è già,
    // sbaglia la regola 2 (il disco scende nella casella libera più in basso, la riga 0 è in basso).
    @Test
    void iDischiSiImpilanoDalBasso() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(3));
        assertEquals(1, p.gioca(3));
        assertEquals(Disco.ROSSO, p.get(0, 3));
        assertEquals(Disco.GIALLO, p.get(1, 3));
    }

    // Perché: un codice che usa la colonna come indice senza controllarla lancerebbe
    // un'eccezione, mentre il contratto dice che isValida è falso e non lancia mai.
    @Test
    void colonnaCheNonEsisteNonEValida() {
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(7));
    }

    // Perché: un codice che cambia il turno prima di controllare la mossa lascerebbe la partita
    // cambiata dopo una mossa non valida; il contratto dice che non deve cambiare niente.
    @Test
    void colonnaPienaNonCambiaNiente() {
        Forza4 p = giocaTutte(new int[] {0, 0, 0, 0, 0, 0});
        Disco turnoPrima = p.getTurno();
        assertFalse(p.isValida(0));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0));
        assertEquals(turnoPrima, p.getTurno());
    }

    // Perché: un codice che non controlla il quattro in fila in verticale, o che dopo la vittoria
    // lascia ancora giocare, sbaglia la regola 3.
    @Test
    void quattroInVerticaleVinceRosso() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
        assertFalse(p.isValida(2));
    }
}