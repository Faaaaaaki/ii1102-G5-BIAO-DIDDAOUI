import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class VolTest {

    // 2
    @Test
    void obtenirVol_retrouveParNumero() {
        Vol v = new Vol("TST-V1", "Paris", "Lyon",
                LocalDateTime.of(2026, 12, 10, 8, 0),
                LocalDateTime.of(2026, 12, 10, 9, 0));
        assertSame(v, Vol.obtenirVol("TST-V1"));
        assertNull(Vol.obtenirVol("INCONNU-XYZ"));
    }

    // 3
    @Test
    void listerVolsParEtat_filtreCorrectement() {
        Vol v = new Vol("TST-V3", "Paris", "Nice",
                LocalDateTime.of(2026, 12, 11, 8, 0),
                LocalDateTime.of(2026, 12, 11, 10, 0));
        v.setEtat(EtatVol.RETARDE);

        assertTrue(Vol.listerVolsParEtat(EtatVol.RETARDE).contains(v));
        assertFalse(Vol.listerVolsParEtat(EtatVol.TERMINE).contains(v));
    }

    // 4
    @Test
    void listerVolsParTrajet_insensibleALaCasse() {
        Vol v = new Vol("TST-V4", "Tokyo", "Osaka",
                LocalDateTime.of(2026, 12, 11, 8, 0),
                LocalDateTime.of(2026, 12, 11, 9, 0));

        assertTrue(Vol.listerVolsParTrajet("tokyo", "OSAKA").contains(v));
    }

    // 5
    @Test
    void annulerVol_changeEtatEtLibereAvion() {
        Avion a = new Avion("F-VOL2", "A320", 180);
        Vol v = new Vol("TST-V6", "Paris", "Berlin",
                LocalDateTime.of(2026, 12, 12, 8, 0),
                LocalDateTime.of(2026, 12, 12, 10, 0));
        a.affecterVol(v);

        v.annulerVol();
        assertEquals(EtatVol.ANNULE, v.getEtat());
        assertNull(v.getAvion());
        assertFalse(a.getVolsAffectes().contains(v));
    }
}