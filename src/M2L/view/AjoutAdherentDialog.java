package M2L.view;

import M2L.Gestion.GestionCategories;
import M2L.Gestion.GestionClubs;
import M2L.model.Categorie;
import M2L.model.Club;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AjoutAdherentDialog extends JDialog {

    private final JTextField tfNom = new JTextField(16);
    private final JTextField tfPrenom = new JTextField(16);
    private final JComboBox<Categorie> cbCategorie;
    private final JComboBox<Club> cbClub;
    private boolean valide = false;


    public AjoutAdherentDialog(Frame owner,
                               GestionCategories gestionCategories,
                               GestionClubs gestionsClubs) {
        super(owner, "Ajouter un adhérent", true);

        // Remplit la combo avec les objets renvoyés par GestionCategories
        cbCategorie = new JComboBox<>(new DefaultComboBoxModel<>(
                gestionCategories.getCategories().toArray(new Categorie[0])
        ));

        // Remplit la combo avec les objets renvoyés par GestionClubs
        cbClub = new JComboBox<>(new DefaultComboBoxModel<>(
                gestionsClubs.getClubs().toArray(new Club[0])
        ));


        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(buildForm(), BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(owner);
    }

    private JPanel buildForm() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;

        p.add(new JLabel("Nom :"), c);
        c.gridx = 1;
        p.add(tfNom, c);

        c.gridx = 0;
        c.gridy++;
        p.add(new JLabel("Prénom :"), c);
        c.gridx = 1;
        p.add(tfPrenom, c);

        c.gridx = 0;
        c.gridy++;
        p.add(new JLabel("Catégorie :"), c);
        c.gridx = 1;
        p.add(cbCategorie, c);

        c.gridx = 0;
        c.gridy++;
        p.add(new JLabel("Club :"), c);
        c.gridx = 1;
        p.add(cbClub, c);

        return p;
    }

    private JPanel buildButtons() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton annuler = new JButton("Annuler");
        annuler.addActionListener(e -> {
            valide = false;
            dispose();
        });

        JButton valider = new JButton("Valider");
        valider.addActionListener(e -> {
            if (tfNom.getText().trim().isEmpty() || tfPrenom.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Merci de renseigner Nom et Prénom.",
                        "Champs requis", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (cbCategorie.getSelectedItem() == null || cbClub.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Merci de sélectionner une catégorie et un club.",
                        "Champs requis", JOptionPane.WARNING_MESSAGE);
                return;
            }
            valide = true;
            dispose();
        });

        p.add(annuler);
        p.add(valider);
        return p;
    }

    // --- Getters ---
    public boolean isValide() {
        return valide;
    }

    public String getNom() {
        return tfNom.getText().trim();
    }

    public String getPrenom() {
        return tfPrenom.getText().trim();
    }

    // ✅ maintenant, ces getters renvoient bien les objets typés
    public Categorie getCategorie() {
        return (Categorie) cbCategorie.getSelectedItem();
    }

    public Club getClub() {
        return (Club) cbClub.getSelectedItem();
    }
}
