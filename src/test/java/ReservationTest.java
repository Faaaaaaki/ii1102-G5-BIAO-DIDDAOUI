import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    @Test
    public void testConfirmation() {
        Reservation r = new Reservation(1, "06/12/2026",
                null, null);

        r.confirmerReservation();

        assertEquals("Confirmee", r.getStatut());
    }

    @Test
    public void testAnnulation() {
        Reservation r = new Reservation(1, "06/12/2026",
                null, null);

        r.annulerReservation();

        assertEquals("Annulee", r.getStatut());
    }

    @Test
    public void testModification() {
        Reservation r = new Reservation(1, "06/12/2026",
                null, null);

        r.modifierReservation("10/12/2026");

        assertEquals("10/12/2026", r.getDateReservation());
    }
}