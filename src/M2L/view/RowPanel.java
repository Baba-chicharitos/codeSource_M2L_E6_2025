 package M2L.view;

import M2L.model.Adherent;

import javax.swing.*;
import javax.swing.border.EmptyBorder; // ✅ fix import
import java.awt.*;
import java.util.function.Consumer;

public class RowPanel extends JPanel {
    private final JCheckBox check = new JCheckBox();
    private final Adherent adherent;

    // ✅ callbacks (toujours initialisés)
    private final Consumer<Adherent> onInfos;
    private final Consumer<Adherent> onModifier;

    // ✅ constructeur COMPLET (avec callbacks)
    public RowPanel(Adherent adherent, String t1, String t2, String t3,
                    Consumer<Adherent> onInfos,
                    Consumer<Adherent> onModifier) {
        this.adherent = adherent;
        // no-op par défaut si null -> évite NPE et satisfait 'final'
        this.onInfos = (onInfos != null) ? onInfos : (ad -> {});
        this.onModifier = (onModifier != null) ? onModifier : (ad -> {});

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210)),
                new EmptyBorder(8,8,8,8)
        ));

        add(check, BorderLayout.WEST);

        JPanel texts = new JPanel(new GridLayout(1,3,16,0));
        texts.add(new JLabel(t1));
        texts.add(new JLabel(t2));
        texts.add(new JLabel(t3));
        add(texts, BorderLayout.CENTER);

        JButton more = new JButton("⋯");
        add(more, BorderLayout.EAST);

        // Menu ⋯
        JPopupMenu menu = new JPopupMenu();
        JMenuItem miInfos = new JMenuItem("Infos");
        JMenuItem miModifier = new JMenuItem("Modifier");
        menu.add(miInfos);
        menu.add(miModifier);

        miInfos.addActionListener(e -> this.onInfos.accept(this.adherent));
        miModifier.addActionListener(e -> this.onModifier.accept(this.adherent));
        more.addActionListener(e -> menu.show(more, 0, more.getHeight()));
    }

    // ✅ constructeur SIMPLE (compat), si tu l’utilises encore ailleurs
    public RowPanel(Adherent adherent, String t1, String t2, String t3) {
        this(adherent, t1, t2, t3, null, null);
    }

    public boolean isSelected() { return check.isSelected(); }
    public Adherent getAdherent() { return adherent; }
}