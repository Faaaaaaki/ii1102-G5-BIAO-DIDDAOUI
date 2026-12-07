import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestionPersonnesTest {

    @Test
    public void testAjouterRechercher() {
        GestionPersonnes g = new GestionPersonnes();
        Personne p = new Personne(1, "Samy", "Paris", "0600000000");

        g.ajouter(p);

        assertEquals(p, g.rechercher(1));
    }

    @Test
    public void testModifier() {
        GestionPersonnes g = new GestionPersonnes();
        Personne p = new Personne(1, "Samy", "Paris", "0600000000");

        g.ajouter(p);
        g.modifier(1, "Paul", "Lyon", "0700000000");

        assertEquals("Paul", p.getNom());
        assertEquals("Lyon", p.getAdresse());
        assertEquals("0700000000", p.getContact());
    }

    @Test
    public void testSupprimer() {
        GestionPersonnes g = new GestionPersonnes();
        Personne p = new Personne(1, "Samy", "Paris", "0600000000");

        g.ajouter(p);
        g.supprimer(1);

        assertNull(g.rechercher(1));
    }
}