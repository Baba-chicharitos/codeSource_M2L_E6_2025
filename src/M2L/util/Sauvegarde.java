package M2L.util;

import M2L.model.Adherent;

import java.io.*;
import java.util.List;

public class Sauvegarde {
    // 💡 Chemin relatif au projet (adapter si besoin)
    private static final String cheminFichier = "src/M2L/ressources/adherents.ser";

    // ✅ Sérialisation : enregistre la liste dans un fichier
    public static void enregistrer(List<Adherent> liste) {
        try {
            File file = new File(cheminFichier);
            file.getParentFile().mkdirs(); // crée le dossier si inexistant

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(liste);
                System.out.println("💾 Sauvegarde réussie dans " + file.getAbsolutePath());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ✅ Désérialisation : charge la liste depuis un fichier
    @SuppressWarnings("unchecked")
    public static List<Adherent> charger() {
        File file = new File(cheminFichier);
        if (!file.exists()) {
            System.out.println("⚠️ Aucun fichier trouvé, liste vide.");
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Adherent>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
