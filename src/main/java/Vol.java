import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Vol {

    private static final List<Vol> registre = new ArrayList<>();

    private String numeroVol;
    private String origine;
    private String destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private EtatVol etat;

    private Avion avion;
    private Pilote pilote;
    private final List<PersonnelCabine> equipeCabine = new ArrayList<>();
    private final List<Passager> passagers = new ArrayList<>();

    public Vol(String numeroVol, String origine, String destination,
               LocalDateTime dateHeureDepart, LocalDateTime dateHeureArrivee) {
        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = EtatVol.PLANIFIE;
        registre.add(this);
    }

    public static Vol obtenirVol(String numeroVol) {
        for (Vol v : registre) {
            if (v.numeroVol.equals(numeroVol)) {
                return v;
            }
        }
        return null;
    }

    /** Supprime un vol du registre. Libère l'avion au passage. */
    public static boolean supprimerVol(String numeroVol) {
        Vol v = obtenirVol(numeroVol);
        if (v == null) return false;
        if (v.avion != null) {
            v.avion.libererVol(v);
            v.avion = null;
        }
        return registre.remove(v);
    }

    public static List<Vol> planifierVol(List<Vol> planning) {
        List<Vol> ajoutes = new ArrayList<>();
        for (Vol v : planning) {
            if (v == null) {
                continue;
            }
            if (!registre.contains(v)) {
                registre.add(v);
            }
            v.setEtat(EtatVol.PLANIFIE);
            ajoutes.add(v);
        }
        return ajoutes;
    }

    /** Accès en lecture au planning */
    public static List<Vol> getRegistre() {
        return Collections.unmodifiableList(registre);
    }

    public boolean affecterVol(Pilote pilote, List<PersonnelCabine> equipeCabine) {
        if (pilote == null || equipeCabine == null || equipeCabine.isEmpty()) {
            return false;
        }
        this.pilote = pilote;
        this.equipeCabine.clear();
        this.equipeCabine.addAll(equipeCabine);

        pilote.affecterVol(this);
        for (PersonnelCabine personnel : equipeCabine) {
            personnel.affecterVol(this);
        }
        return true;
    }

    public List<Passager> ListingPassager() {
        return Collections.unmodifiableList(passagers);
    }

    public void ajouterPassager(Passager p) {
        if (!passagers.contains(p)) {
            passagers.add(p);
        }
    }

    public void supprimerPassager(Passager p) {
        passagers.remove(p);
    }

    public void annulerVol() {
        this.etat = EtatVol.ANNULE;
        if (avion != null) {
            avion.libererVol(this);
            avion = null;
        }
    }

    public void modifierVol(LocalDateTime nouveauDepart, LocalDateTime nouvelleArrivee) {
        if (avion != null && !avion.verifierDisponibilite(nouveauDepart, nouvelleArrivee, this)) {
            throw new IllegalStateException("L'avion n'est plus disponible sur le nouveau créneau.");
        }
        this.dateHeureDepart = nouveauDepart;
        this.dateHeureArrivee = nouvelleArrivee;
    }

    public int getNombrePassagers() { return passagers.size(); }

    // --- Getters ---
    public String getNumeroVol()               { return numeroVol; }
    public String getOrigine()                 { return origine; }
    public String getDestination()             { return destination; }
    public LocalDateTime getDateHeureDepart()  { return dateHeureDepart; }
    public LocalDateTime getDateHeureArrivee() { return dateHeureArrivee; }
    public EtatVol getEtat()                   { return etat; }
    public Avion getAvion()                    { return avion; }
    public Pilote getPilote()                  { return pilote; }

    public void setAvion(Avion avion) { this.avion = avion; }
    public void setEtat(EtatVol etat) { this.etat = etat; }

    // --- Listing des vols ---
    public static List<Vol> listerTousLesVols() {
        return new ArrayList<>(registre);
    }

    public static List<Vol> listerVolsParEtat(EtatVol etat) {
        return registre.stream()
                .filter(v -> v.etat == etat)
                .collect(Collectors.toList());
    }

    public static List<Vol> listerVolsParTrajet(String origine, String destination) {
        return registre.stream()
                .filter(v -> v.origine.equalsIgnoreCase(origine)
                        && v.destination.equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    public static List<Vol> listerVolsParAvion(String immatriculation) {
        return registre.stream()
                .filter(v -> v.avion != null
                        && v.avion.getImmatriculation().equalsIgnoreCase(immatriculation))
                .collect(Collectors.toList());
    }

    public static void afficherListing(List<Vol> vols) {
        if (vols == null || vols.isEmpty()) {
            System.out.println("Aucun vol à afficher.");
            return;
        }
        System.out.println("===== Listing des vols (" + vols.size() + ") =====");
        for (Vol v : vols) {
            System.out.println(v);
        }
        System.out.println("==================================");
    }

    @Override
    public String toString() {
        return String.format("Vol %s : %s -> %s | %s -> %s | etat=%s | avion=%s",
                numeroVol, origine, destination, dateHeureDepart, dateHeureArrivee, etat,
                avion != null ? avion.getImmatriculation() : "non affecte");
    }
}