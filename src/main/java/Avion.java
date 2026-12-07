import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Avion {
    private String immatriculation;
    private String modele;
    private int capacite;

    private final List<Vol> volsAffectes = new ArrayList<>();

    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
    }

    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee, Vol volCandidat) {
        if (depart == null || arrivee == null || !depart.isBefore(arrivee)) {
            throw new IllegalArgumentException("Créneau invalide : le départ doit précéder l'arrivée.");
        }
        for (Vol v : volsAffectes) {
            if (v == volCandidat || v.getEtat() == EtatVol.ANNULE) {
                continue;
            }
            boolean chevauchement = depart.isBefore(v.getDateHeureArrivee())
                    && v.getDateHeureDepart().isBefore(arrivee);
            if (chevauchement) {
                return false;
            }
        }
        return true;
    }

    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee) {
        return verifierDisponibilite(depart, arrivee, null);
    }

    /** affecterVol : affecte cet avion au vol si le créneau est libre et la capacité suffisante. */
    public boolean affecterVol(Vol vol) {
        if (!verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee(), vol)) {
            return false;
        }
        if (vol.getNombrePassagers() > capacite) {
            return false;
        }
        if (!volsAffectes.contains(vol)) {
            volsAffectes.add(vol);
        }
        vol.setAvion(this);
        return true;
    }

    /** libererVol : retire le vol de cet avion (en cas d'annulation). */
    public void libererVol(Vol vol) {
        volsAffectes.remove(vol);
    }

    // Getters
    public String getImmatriculation() { return immatriculation; }
    public String getModele() { return modele; }
    public int getCapacite() { return capacite; }
    public List<Vol> getVolsAffectes() { return List.copyOf(volsAffectes); }

    // Setters (Update)
    public void setModele(String modele)  { this.modele = modele; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
}