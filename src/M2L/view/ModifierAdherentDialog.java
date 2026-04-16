// M2L.view.ModifierAdherentDialog.java
package M2L.view;

import M2L.Gestion.GestionCategories;
import M2L.Gestion.GestionClubs;
import M2L.model.Adherent;
import M2L.model.Categorie;
import M2L.model.Club;

import javax.swing.*;
import java.awt.*;

public class ModifierAdherentDialog extends JDialog {
    private final JTextField tfNom = new JTextField(16);
    private final JTextField tfPrenom = new JTextField(16);
    private final JTextField tfTel = new JTextField(16);
    private final JTextField tfAdresse = new JTextField(16);
    private final JTextField tfMail = new JTextField(16);
    private final JComboBox<Categorie> cbCategorie;
    private final JComboBox<Club> cbClub;
    private boolean valide = false;

    public ModifierAdherentDialog(Frame owner,
                                  GestionCategories gestCat,
                                  GestionClubs gestClub,
                                  Adherent a) {
        super(owner, "Modifier un adhérent", true);

        cbCategorie = new JComboBox<>(new DefaultComboBoxModel<>(
                gestCat.getCategories().toArray(new Categorie[0])
        ));
        cbClub = new JComboBox<>(new DefaultComboBoxModel<>(
                gestClub.getClubs().toArray(new Club[0])
        ));

        // Pré-remplir
        tfNom.setText(a.getNom());
        tfPrenom.setText(a.getPrenom());
        tfAdresse.setText(a.getAdresse());
        tfTel.setText(a.getTel1() == null ? "" : a.getTel1());
        tfMail.setText(a.getEmail() == null ? "" : a.getEmail());


        try { tfTel.setText(String.valueOf(Adherent.class.getMethod("getTel").invoke(a))); } catch (Exception ignored) {}
        try { tfMail.setText(String.valueOf(Adherent.class.getMethod("getMail").invoke(a))); } catch (Exception ignored) {}

        // Sélectionner catégorie/club par ID (instances différentes possibles)
        if (a.getCategorie() != null) selectCategorieById(a.getCategorie().getIdCategorie());
        if (a.getClub() != null) selectClubById(a.getClub().getIdClub());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(buildForm(), BorderLayout.CENTER);
        add(buildButtons(), BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(owner);
    }

    private void selectCategorieById(int id) {
        for (int i = 0; i < cbCategorie.getItemCount(); i++) {
            if (cbCategorie.getItemAt(i).getIdCategorie() == id) {
                cbCategorie.setSelectedIndex(i);
                break;
            }
        }
    }

    private void selectClubById(int id) {
        for (int i = 0; i < cbClub.getItemCount(); i++) {
            if (cbClub.getItemAt(i).getIdClub() == id) {
                cbClub.setSelectedIndex(i);
                break;
            }
        }
    }

    private JPanel buildForm() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0; c.gridy = 0;

        p.add(new JLabel("Nom :"), c);          c.gridx = 1; p.add(tfNom, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Prénom :"), c);       c.gridx = 1; p.add(tfPrenom, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Téléphone :"), c);    c.gridx = 1; p.add(tfTel, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Adresse :"), c);      c.gridx = 1; p.add(tfAdresse, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Mail :"), c);         c.gridx = 1; p.add(tfMail, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Catégorie :"), c);    c.gridx = 1; p.add(cbCategorie, c);
        c.gridx = 0; c.gridy++;
        p.add(new JLabel("Club :"), c);         c.gridx = 1; p.add(cbClub, c);

        return p;
    }

    private JPanel buildButtons() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton annuler = new JButton("Annuler");
        annuler.addActionListener(e -> { valide = false; dispose(); });

        JButton valider = new JButton("Enregistrer");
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

    // Getters
    public boolean isValide()     { return valide; }
    public String getNom()        { return tfNom.getText().trim(); }
    public String getPrenom()     { return tfPrenom.getText().trim(); }
    public String getTel()        { return tfTel.getText().trim(); }     // adapte si besoin
    public String getAdresse()    { return tfAdresse.getText().trim(); }
    public String getMail()       { return tfMail.getText().trim(); }    // adapte si besoin
    public Categorie getCategorie(){ return (Categorie) cbCategorie.getSelectedItem(); }
    public Club getClub()         { return (Club) cbClub.getSelectedItem(); }
}

