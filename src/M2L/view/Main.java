package M2L.view;

import M2L.Gestion.*;
import M2L.model.Adherent;
import M2L.model.Categorie;
import M2L.model.Club;
import M2L.util.Sauvegarde;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lancement application M2L ===");

        // === 1. Charger catégories depuis XML ===
        GestionCategories gCat = new GestionCategories();
        gCat.chargerDepuisXML("src/M2L/ressources/categorie.xml");
        System.out.println("\n📂 Catégories disponibles :");
        for (Categorie c : gCat.getCategories()) {
            System.out.println(" - " + c.getIdCategorie() + " : " + c.getNom() + " (" + c.getCode() + ")");

        }

        // === 2. Charger clubs depuis XML ===
        GestionClubs gClub = new GestionClubs();
        gClub.chargerDepuisXML("src/M2L/ressources/club.xml");
        System.out.println("\n📂 Clubs disponibles :");
        for (Club cl : gClub.getClubs()) {
            System.out.println(" - " + cl.getIdClub() + " : " + cl.getNom());
        }

        // === 3. Charger les adhérents déjà enregistrés ===
        GestionAdherents gAdh = new GestionAdherents();
        List<Adherent> adherentsCharges = Sauvegarde.charger();
        if (adherentsCharges != null) {
            gAdh.setAdherents(adherentsCharges);
            System.out.println("\n✅ Adhérents rechargés depuis le fichier");
        } else {
            System.out.println("\n⚠️ Aucun adhérent trouvé, liste vide pour l’instant");
        }



        // === 4. Ajouter un nouvel adhérent ===
        if (!gCat.getCategories().isEmpty() && !gClub.getClubs().isEmpty()) {
            Categorie cat = gCat.getCategories().get(0); // première catégorie
            Club club = gClub.getClubs().get(0);         // premier club

            Adherent testAdh = new Adherent( "TestNom", "TestPrenom", cat, club);
            gAdh.ajouterAdherent(testAdh);
            System.out.println("\n🆕 Nouvel adhérent ajouté : " + testAdh);
        }

        // === 5. Sauvegarde de la liste mise à jour ===
        Sauvegarde.enregistrer(gAdh.getAdherents());

        // === 6. Relire pour vérifier que la sérialisation fonctionne ===
        List<Adherent> adherentsReload = Sauvegarde.charger();
        System.out.println("\n📂 Adhérents après rechargement :");
        if (adherentsReload != null) {
            for (Adherent a : adherentsReload) {
                System.out.println(" - " + a);
            }
        }

        System.out.println("\n=== Fin du test M2L ===");
        MaListeUI.launchUI();
    }
}
