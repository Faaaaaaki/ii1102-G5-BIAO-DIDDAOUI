import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestionReservationsTest {

    @Test
    public void testAjouterRechercher() {
        GestionReservations g = new GestionReservations();
        Reservation r = new Reservation(1, "07/12/2026", null, null);

        g.ajouter(r);

        assertEquals(r, g.rechercher(1));
    }

    @Test
    public void testModifier() {
        GestionReservations g = new GestionReservations();
        Reservation r = new Reservation(1, "07/12/2026", null, null);

        g.ajouter(r);
        g.modifier(1, "10/12/2026");

        assertEquals("10/12/2026", r.getDateReservation());
    }

    @Test
    public void testSupprimer() {
        GestionReservations g = new GestionReservations();
        Reservation r = new Reservation(1, "07/12/2026", null, null);

        g.ajouter(r);
        g.supprimer(1);

        assertNull(g.rechercher(1));
    }
}