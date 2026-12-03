import java.util.ArrayList;

public class GestionPersonnes {

    private ArrayList<Personne> personnes = new ArrayList<>();

    public void ajouter(Personne p) {
        personnes.add(p);
    }

    public Personne rechercher(int id) {
        for (Personne p : personnes) {
            if (p.getIdentifiant() == id) {
                return p;
            }
        }
        return null;
    }

    public void modifier(int id, String nom, String adresse, String contact) {
        Personne p = rechercher(id);

        if (p != null) {
            p.setNom(nom);
            p.setAdresse(adresse);
            p.setContact(contact);
        }
    }

    public void supprimer(int id) {
        Personne p = rechercher(id);

        if (p != null) {
            personnes.remove(p);
        }
    }

    public void afficher() {
        for (Personne p : personnes) {
            p.obtenirInfos();
        }
    }
}