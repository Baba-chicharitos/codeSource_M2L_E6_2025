package M2L.Gestion;

import M2L.model.Adherent;
import java.util.ArrayList;
import java.util.List;

public class GestionAdherents {
    private List<Adherent> adherents = new ArrayList<>();

    // ✅ Ajouter un adhérent
    public void ajouterAdherent(Adherent a) {
        adherents.add(a);
        System.out.println("✅ Adhérent ajouté : " + a);
    }

    // ✅ Rechercher par ID
    public Adherent rechercherParId(int id) {
        return adherents.stream()
                .filter(a -> a.getIdAdherent() == id)
                .findFirst()
                .orElse(null);
    }

    // ✅ Modifier un adhérent (nom, prénom, etc.)
    public boolean modifierAdherent(int id, String nouveauNom, String nouveauPrenom) {
        Adherent a = rechercherParId(id);
        if (a != null) {
            a.setNom(nouveauNom);
            a.setPrenom(nouveauPrenom);
            System.out.println("✏️ Adhérent modifié : " + a);
            return true;
        }
        return false;
    }

    // ✅ Supprimer un adhérent
    public boolean supprimerAdherent(int id) {
        return adherents.removeIf(a -> a.getIdAdherent() == id);
    }

    // ✅ Lister tous les adhérents
    public List<Adherent> listerAdherents() {
        return adherents;
    }

    // Getter/Setter (utile pour la sérialisation)
    public List<Adherent> getAdherents() {
        return adherents;
    }

    public void setAdherents(List<Adherent> adherents) {
        this.adherents = adherents;
    }
}
