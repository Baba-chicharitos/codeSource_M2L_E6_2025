package M2L.view;

import M2L.Gestion.GestionAdherents;
import M2L.model.Adherent;
import M2L.util.Sauvegarde;
import M2L.Gestion.GestionCategories;
import M2L.Gestion.GestionClubs;
import M2L.model.Club;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;


public class MaListeUI extends JFrame {

    private JPanel listPanel;
    private JTextField search;
    // conteneur vertical des RowPanel
    private GestionAdherents gAdh;
    private final GestionCategories gestionCategorie = new GestionCategories();
    private final GestionClubs gestionClub = new GestionClubs(); // adapte si le nom diffère
// source de vérité des adhérents

    public MaListeUI() {
        super("Ma liste");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(12,12,12,12));
        setContentPane(root);

        // Header
        root.add(buildHeader(), BorderLayout.NORTH);

        // LISTE (dans un ScrollPane)
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        root.add(scroll, BorderLayout.CENTER);

        // === 3. Charger les adhérents déjà enregistrés ===
        gAdh = new GestionAdherents();
        List<Adherent> adherentsCharges = Sauvegarde.charger(); // ta méthode existante
        if (adherentsCharges != null) {
            gAdh.setAdherents(adherentsCharges);
            System.out.println("\n✅ Adhérents rechargés depuis le fichier");
        } else {
            System.out.println("\n⚠️ Aucun adhérent trouvé, liste vide pour l’instant");
        }

        // === 4. Charge les fichiers club et categorie
        gestionCategorie.chargerDepuisXML("src/M2L/ressources/categorie.xml");
        gestionClub.chargerDepuisXML("src/M2L/ressources/club.xml");

        System.out.println("catégories = " + gestionCategorie.getCategories().size()
                + " | clubs = " + gestionClub.getClubs().size());
        // Afficher 1 RowPanel par adhérent
        rafraichirListe();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("L L E", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        title.setBorder(new EmptyBorder(0,0,8,0));
        header.add(title);

        JPanel toolbar = new JPanel(new BorderLayout(8,0));

        // Bouton +
        JButton addBtn = new JButton("+");
        addBtn.setPreferredSize(new Dimension(40, 36));
        addBtn.addActionListener(e -> ouvrirDialogueAjout());
        toolbar.add(addBtn, BorderLayout.WEST);

        // Barre de recherche
        // Barre de recherche
        search = new JTextField(); // et pas "JTextField search = ..."
        search.setToolTipText("Tapez puis Entrée pour filtrer");
        search.addActionListener(e -> appliquerFiltre()); // Enter
        toolbar.add(search, BorderLayout.CENTER);


        // À droite : deux boutons + poubelle (comme tu avais)
        JPanel linksPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        JButton link1 = new JButton("Adhésion");
        JButton link2 = new JButton("Clubs");
        JButton trashBtn = new JButton("🗑");
        trashBtn.setPreferredSize(new Dimension(50, 36));

        link1.addActionListener(e -> new AdhesionInterface().setVisible(true));
        link2.addActionListener(e -> new ClubInterface().setVisible(true));
        trashBtn.addActionListener(e -> supprimerSelection());


        linksPanel.add(link1);
        linksPanel.add(link2);
        linksPanel.add(trashBtn);
        toolbar.add(linksPanel, BorderLayout.EAST);

        header.add(toolbar);
        return header;
    }

    /** Recharge l’UI : 1 RowPanel par adhérent dans gAdh */
    private void rafraichirListe(List<Adherent> list) {
        listPanel.removeAll();

        for (Adherent a : list) {
            String col1 = a.getPrenom() + " " + a.getNom();
            String col2 = a.getAdresse();
            String col3 = a.getPratique();

            listPanel.add(new RowPanel(
                    a,
                    col1,
                    col2,
                    col3,
                    ad -> voirInfos(ad),        // ou this::voirInfos si la signature est (Adherent)->void
                    ad -> modifierAdherent(ad)  // idem
            ));
            listPanel.add(Box.createVerticalStrut(8));
        }


        listPanel.revalidate();
        listPanel.repaint();
    }


    private void rafraichirListe() {
        rafraichirListe(gAdh.getAdherents());
    }


    /** + ouvre la fenêtre d’ajout, ajoute au modèle puis rafraîchit l’affichage */
    private void ouvrirDialogueAjout() {

        AjoutAdherentDialog dialog = new AjoutAdherentDialog(this, gestionCategorie, gestionClub );
        dialog.setVisible(true);

        if (dialog.isValide()) {
            // Construire un Adherent depuis les champs du dialog
            Adherent a = new Adherent(dialog.getNom(), dialog.getPrenom(), dialog.getCategorie(), dialog.getClub());
            a.setNom(dialog.getNom());
            a.setPrenom(dialog.getPrenom());
            a.setCategorie(dialog.getCategorie());
            a.setClub(dialog.getClub());

            // Ajout dans la gestion +
            gAdh.ajouterAdherent(a);
            Sauvegarde.enregistrer(gAdh.getAdherents());


            // Rafraîchir l’interface
            rafraichirListe();
        }
    }

    private void supprimerSelection() {
        java.util.List<Adherent> aSupprimer = new java.util.ArrayList<>();

        for (Component comp : listPanel.getComponents()) {
            if (comp instanceof RowPanel rp && rp.isSelected()) {
                aSupprimer.add(rp.getAdherent());
            }
        }

        if (aSupprimer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sélectionne au moins un adhérent.",
                    "Aucun sélectionné", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Supprimer " + aSupprimer.size() + " adhérent(s) ?",
                "Confirmation",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (confirm != JOptionPane.OK_OPTION) return;

        // suppression dans le gestionnaire (par id)
        for (Adherent a : aSupprimer) {
            gAdh.supprimerAdherent(a.getIdAdherent());
        }

        Sauvegarde.enregistrer(gAdh.getAdherents());

        // refresh UI
        rafraichirListe();
    }

    private void appliquerFiltre() {
        String q = (search.getText() == null) ? "" : search.getText().trim().toLowerCase();
        List<Adherent> base = gAdh.getAdherents();

        if (q.isEmpty()) {
            rafraichirListe(base); // <-- nécessite la surcharge ci-dessus
            return;
        }

        List<Adherent> filtres = base.stream().filter(a -> {
            String nom      = a.getNom()      != null ? a.getNom().toLowerCase()      : "";
            String prenom   = a.getPrenom()   != null ? a.getPrenom().toLowerCase()   : "";
            String adresse  = a.getAdresse()  != null ? a.getAdresse().toLowerCase()  : "";
            String pratique = a.getPratique() != null ? a.getPratique().toLowerCase() : "";
            String club     = (a.getClub() != null && a.getClub().getNom() != null)
                    ? a.getClub().getNom().toLowerCase() : "";
            String cat      = (a.getCategorie() != null && a.getCategorie().getNom() != null)
                    ? a.getCategorie().getNom().toLowerCase() : "";
            return nom.contains(q) || prenom.contains(q) || adresse.contains(q)
                    || pratique.contains(q) || club.contains(q) || cat.contains(q);
        }).collect(Collectors.toList()); // <-- au lieu de .toList()

        rafraichirListe(filtres); // <-- nécessite la surcharge
    }

    private void voirInfos(Adherent a) {
        String club = (a.getClub() != null) ? a.getClub().getNom() : "";
        String cat  = (a.getCategorie() != null) ? a.getCategorie().getNom() : "";

        String msg = """
            Nom : %s
            Prénom : %s
            Téléphone : %s
            Adresse : %s
            Mail : %s
            Club : %s
            Catégorie : %s
            """.formatted(
                safe(a.getNom()),
                safe(a.getPrenom()),
                safe(a.getTel1()),
                safe(a.getAdresse()),
                safe(a.getEmail()),
                club,
                cat
        );
        JOptionPane.showMessageDialog(this, msg, "Infos adhérent", JOptionPane.INFORMATION_MESSAGE);
    }

    private static String safe(String s) { return s == null ? "" : s; }

    private void modifierAdherent(Adherent a) {
        // Dialog d’édition pré-rempli
        ModifierAdherentDialog d = new ModifierAdherentDialog(this, gestionCategorie, gestionClub, a);
        d.setVisible(true);
        if (!d.isValide()) return;

        // Mise à jour de l’objet
        a.setNom(d.getNom());
        a.setPrenom(d.getPrenom());
        a.setAdresse(d.getAdresse());
        a.setCategorie(d.getCategorie());
        a.setTel1(d.getTel());
        a.setEmail(d.getMail());
        a.setClub(d.getClub());

        // Adapte si tes noms de setters diffèrent :
        try { Adherent.class.getMethod("setTel", String.class).invoke(a, d.getTel()); } catch (Exception ignored) {}
        try { Adherent.class.getMethod("setMail", String.class).invoke(a, d.getMail()); } catch (Exception ignored) {}

        // Persiste + refresh (et garde un filtre éventuel)
        M2L.util.Sauvegarde.enregistrer(gAdh.getAdherents());
        appliquerFiltre(); // ou rafraichirListe();
    }





    public static void launchUI() {
        SwingUtilities.invokeLater(() -> new MaListeUI().setVisible(true));
    }
}
