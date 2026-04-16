package M2L.view;

import javax.swing.*;
import java.awt.*;

public class AdhesionInterface extends JFrame {
    public AdhesionInterface() {
        super("Adhésion");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        add(new JLabel("Interface 1 (contenu à définir)", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}

