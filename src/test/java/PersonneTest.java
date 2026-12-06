import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonneTest {

    @Test
    public void testConstructeur() {
        Personne p = new Personne(1, "Samy", "Paris", "0600000000");

        assertEquals(1, p.getIdentifiant());
        assertEquals("Samy", p.getNom());
        assertEquals("Paris", p.getAdresse());
        assertEquals("0600000000", p.getContact());
    }

    @Test
    public void testModification() {
        Personne p = new Personne(1, "Samy", "Paris", "0600000000");

        p.setNom("Paul");
        p.setAdresse("Lyon");

        assertEquals("Paul", p.getNom());
        assertEquals("Lyon", p.getAdresse());
    }
}