package view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import controller.BlackjackController;

public class StartDialog extends JDialog {
    public static class LigneJoueur {
        public boolean isIA;
        public String nom;
        public double solde;
        public double mise;

        LigneJoueur(boolean ia, String nom, double solde, double mise) {
            this.isIA = ia;
            this.nom = nom;
            this.solde = solde;
            this.mise = mise;
        }
    }

    private final JComboBox<String> comboDeck = new JComboBox<>(new String[]{"52 cartes", "32 cartes"});
    private final JSpinner spinnerHumains = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
    private final JSpinner spinnerIA = new JSpinner(new SpinnerNumberModel(0, 0, 2, 1));
    private final List<Row> rowsHumains = new ArrayList<>();
    private final List<Row> rowsIA = new ArrayList<>();

    private static class Row {
        boolean isIA;
        JTextField nom;
        JSpinner solde = new JSpinner(new SpinnerNumberModel(100.0, 10.0, 100_000.0, 10.0));
        JSpinner mise = new JSpinner(new SpinnerNumberModel(10.0, 5.0, 1000.0, 5.0));

        Row(boolean isIA, int numero) {
            this.isIA = isIA;
            if (isIA) {
                nom = new JTextField("IA-" + numero, 12);
            } else {
                nom = new JTextField("Joueur-" + numero, 12);
            }
        }

        JPanel panel() {
            JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            
            if (isIA) {
                p.setBackground(new Color(255, 250, 240)); // Beige clair pour IA
                p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 140, 100), 2),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            } else {
                p.setBackground(new Color(240, 255, 240)); // Vert clair pour humain
                p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(100, 180, 100), 2),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            }

            // Icône
            JLabel icone = new JLabel(isIA ? "🤖" : "👤");
            icone.setFont(new Font("Serif", Font.PLAIN, 24));
            icone.setPreferredSize(new Dimension(35, 25));

            JLabel lblNom = new JLabel("Nom:");
            lblNom.setPreferredSize(new Dimension(40, 25));
            lblNom.setFont(new Font("Arial", Font.BOLD, 12));
            nom.setPreferredSize(new Dimension(120, 25));

            JLabel lblSolde = new JLabel("Solde:");
            lblSolde.setPreferredSize(new Dimension(45, 25));
            lblSolde.setFont(new Font("Arial", Font.BOLD, 12));
            solde.setPreferredSize(new Dimension(100, 25));
            JSpinner.NumberEditor editorSolde = new JSpinner.NumberEditor(solde, "0.00");
            solde.setEditor(editorSolde);

            JLabel lblMise = new JLabel("Mise:");
            lblMise.setPreferredSize(new Dimension(40, 25));
            lblMise.setFont(new Font("Arial", Font.BOLD, 12));
            mise.setPreferredSize(new Dimension(80, 25));
            JSpinner.NumberEditor editorMise = new JSpinner.NumberEditor(mise, "0.00");
            mise.setEditor(editorMise);

            p.add(icone);
            p.add(lblNom);
            p.add(nom);
            p.add(lblSolde);
            p.add(solde);
            p.add(lblMise);
            p.add(mise);

            return p;
        }
    }

    public StartDialog(JFrame parent, BlackjackController controller) {
        super(parent, "🎰 Configuration de la partie", true);
        setSize(750, 550);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // === TOP ===
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(new Color(220, 240, 255));
        top.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 150, 200), 2),
            "⚙️ Paramètres de la partie",
            0, 0,
            new Font("Arial", Font.BOLD, 14)
        ));

        // Type de jeu
        JPanel panelDeck = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelDeck.setOpaque(false);
        JLabel lblDeck = new JLabel("Type de jeu:");
        lblDeck.setFont(new Font("Arial", Font.BOLD, 13));
        comboDeck.setPreferredSize(new Dimension(120, 30));
        panelDeck.add(lblDeck);
        panelDeck.add(comboDeck);

        // Nombre de joueurs
        JPanel panelJoueurs = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelJoueurs.setOpaque(false);
        
        JLabel lblHumains = new JLabel("👤 Joueurs humains:");
        lblHumains.setFont(new Font("Arial", Font.BOLD, 13));
        lblHumains.setForeground(new Color(0, 100, 0));
        spinnerHumains.setPreferredSize(new Dimension(60, 30));
        
        JLabel lblIA = new JLabel("🤖 Joueurs IA:");
        lblIA.setFont(new Font("Arial", Font.BOLD, 13));
        lblIA.setForeground(new Color(150, 100, 50));
        spinnerIA.setPreferredSize(new Dimension(60, 30));
        
        panelJoueurs.add(lblHumains);
        panelJoueurs.add(spinnerHumains);
        panelJoueurs.add(Box.createHorizontalStrut(20));
        panelJoueurs.add(lblIA);
        panelJoueurs.add(spinnerIA);

        top.add(panelDeck);
        top.add(panelJoueurs);

        // === CENTER ===
        JPanel centerWrapper = new JPanel(new GridLayout(2, 1, 10, 10));
        centerWrapper.setBackground(Color.WHITE);
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel joueurs humains
        JPanel panelHumains = new JPanel();
        panelHumains.setLayout(new BoxLayout(panelHumains, BoxLayout.Y_AXIS));
        panelHumains.setBackground(Color.WHITE);
        JScrollPane scrollHumains = new JScrollPane(panelHumains);
        scrollHumains.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 180, 100), 2),
            "👤 Joueurs Humains (vous contrôlez leur jeu)",
            0, 0,
            new Font("Arial", Font.BOLD, 13),
            new Color(0, 100, 0)
        ));

        // Panel joueurs IA
        JPanel panelIA = new JPanel();
        panelIA.setLayout(new BoxLayout(panelIA, BoxLayout.Y_AXIS));
        panelIA.setBackground(Color.WHITE);
        JScrollPane scrollIA = new JScrollPane(panelIA);
        scrollIA.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 140, 100), 2),
            "🤖 Joueurs IA (jouent automatiquement)",
            0, 0,
            new Font("Arial", Font.BOLD, 13),
            new Color(150, 100, 50)
        ));

        centerWrapper.add(scrollHumains);
        centerWrapper.add(scrollIA);

        // Fonction pour reconstruire les listes
        Runnable rebuild = () -> {
            // Joueurs humains
            panelHumains.removeAll();
            rowsHumains.clear();
            int nbHumains = (Integer) spinnerHumains.getValue();
            for (int i = 0; i < nbHumains; i++) {
                Row r = new Row(false, i + 1);
                rowsHumains.add(r);
                panelHumains.add(r.panel());
                panelHumains.add(Box.createVerticalStrut(10));
            }

            // Joueurs IA
            panelIA.removeAll();
            rowsIA.clear();
            int nbIA = (Integer) spinnerIA.getValue();
            for (int i = 0; i < nbIA; i++) {
                Row r = new Row(true, i + 1);
                rowsIA.add(r);
                panelIA.add(r.panel());
                panelIA.add(Box.createVerticalStrut(10));
            }

            panelHumains.revalidate();
            panelHumains.repaint();
            panelIA.revalidate();
            panelIA.repaint();
        };

        spinnerHumains.addChangeListener(e -> rebuild.run());
        spinnerIA.addChangeListener(e -> rebuild.run());
        rebuild.run();

        // === BOTTOM ===
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottom.setBackground(Color.WHITE);

        JButton cancel = new JButton("❌ Annuler");
        cancel.setPreferredSize(new Dimension(120, 40));
        cancel.setBackground(new Color(255, 150, 150));
        cancel.setForeground(Color.BLACK); // TEXTE NOIR
        cancel.setFocusPainted(false);
        cancel.setFont(new Font("Arial", Font.BOLD, 13));
        cancel.setOpaque(true);
        cancel.addActionListener(e -> dispose());

        JButton ok = new JButton("✓ Démarrer la partie");
        ok.setPreferredSize(new Dimension(180, 40));
        ok.setBackground(new Color(120, 220, 130));
        ok.setForeground(Color.BLACK); // TEXTE NOIR
        ok.setFocusPainted(false);
        ok.setFont(new Font("Arial", Font.BOLD, 13));
        ok.setOpaque(true);

        // Ajouter effet de survol pour les boutons
        addHoverEffect(cancel);
        addHoverEffect(ok);

        ok.addActionListener(e -> {
            int deck = comboDeck.getSelectedIndex() == 0 ? 52 : 32;
            List<LigneJoueur> lignes = new ArrayList<>();

            // Ajouter les joueurs humains
            for (Row r : rowsHumains) {
                String nomJoueur = r.nom.getText().trim();
                if (nomJoueur.isEmpty()) {
                    nomJoueur = "Joueur";
                }
                lignes.add(new LigneJoueur(
                    false,
                    nomJoueur,
                    ((Number) r.solde.getValue()).doubleValue(),
                    ((Number) r.mise.getValue()).doubleValue()
                ));
            }

            // Ajouter les joueurs IA
            for (Row r : rowsIA) {
                String nomJoueur = r.nom.getText().trim();
                if (nomJoueur.isEmpty()) {
                    nomJoueur = "IA";
                }
                lignes.add(new LigneJoueur(
                    true,
                    nomJoueur,
                    ((Number) r.solde.getValue()).doubleValue(),
                    ((Number) r.mise.getValue()).doubleValue()
                ));
            }

            controller.appliquerConfiguration(deck, lignes.size(), lignes);
            dispose();
        });

        bottom.add(cancel);
        bottom.add(ok);

        // Ajouter les composants
        add(top, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Ajoute un effet de survol à un bouton
     */
    private void addHoverEffect(JButton button) {
        Color originalBg = button.getBackground();
        Color hoverBg = brightness(originalBg, 1.15f);
        Color pressBg = brightness(originalBg, 0.85f);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 215, 0), 2, true),
                        BorderFactory.createEmptyBorder(5, 15, 5, 15)
                    ));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalBg);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                button.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(pressBg);
                }
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                }
            }
        });
    }

    private Color brightness(Color color, float factor) {
        int r = Math.min(255, (int)(color.getRed() * factor));
        int g = Math.min(255, (int)(color.getGreen() * factor));
        int b = Math.min(255, (int)(color.getBlue() * factor));
        return new Color(r, g, b);
    }
}