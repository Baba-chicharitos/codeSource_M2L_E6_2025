package M2L.view;

import M2L.Gestion.GestionClubs;
import M2L.model.Club; // <-- adapte le package à ta classe Club

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClubInterface extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private GestionClubs gClubs;

    public ClubInterface() {
        super("Liste des clubs");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);

        // Colonnes visibles
        model = new DefaultTableModel(new Object[]{"Nom", "Adresse", "Téléphone"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Action quand on clique sur une ligne
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Club c = gClubs.getClubs().get(row);
                String details = """
                        Nom : %s
                        Adresse : %s
                        Téléphone : %s
                        Mail : %s
                        Site : %s
                        """.formatted(
                        c.getNom(), c.getAdresse(), c.getTel(),
                        c.getMail(), c.getSiteWeb()
                );
                JOptionPane.showMessageDialog(this, details, "Détails du club", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Charger XML via ta classe existante
        gClubs = new GestionClubs();
        gClubs.chargerDepuisXML("src/M2L/ressources/club.xml");

        // Remplir le tableau
        remplirTableau();
    }

    private void remplirTableau() {
        model.setRowCount(0);
        for (Club c : gClubs.getClubs()) {
            model.addRow(new Object[]{ c.getNom(), c.getAdresse(), c.getTel() });
        }
    }
}
