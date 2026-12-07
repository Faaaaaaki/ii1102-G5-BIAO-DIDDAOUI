import java.util.ArrayList;
import java.util.List;

public class Aeroport {
    private String nom;
    private String ville;
    private String description;

    private final List<Vol> departs = new ArrayList<>();
    private final List<Vol> arrivees = new ArrayList<>();

    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
    }

    /** affecterVol : rattache un vol à cet aéroport */
    public void affecterVol(Vol vol, boolean auDepart) {
        if (auDepart) {
            if (!departs.contains(vol)) departs.add(vol);
        } else {
            if (!arrivees.contains(vol)) arrivees.add(vol);
        }
    }

    /** retirerVol : détache un vol de cet aéroport . */
    public void retirerVol(Vol vol) {
        departs.remove(vol);
        arrivees.remove(vol);
    }

    public List<Vol> getDeparts()  { return List.copyOf(departs); }
    public List<Vol> getArrivees() { return List.copyOf(arrivees); }

    public String getNom()         { return nom; }
    public String getVille()       { return ville; }
    public String getDescription() { return description; }
}