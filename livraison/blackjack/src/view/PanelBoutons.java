package view;

import javax.swing.*;
import java.awt.*;
import controller.BlackjackController;

public class PanelBoutons extends JPanel {
    // Boutons avec TEXTE NOIR sur fond clair pour une VISIBILITÉ MAXIMALE
    private final JButton btnLancer = styledButton(" LANCER", new Color(100, 180, 255), Color.BLACK);
    private final JButton btnTirer = styledButton(" TIRER", new Color(100, 220, 100), Color.BLACK);
    private final JButton btnRester = styledButton(" RESTER", new Color(255, 180, 80), Color.BLACK);
    private final JButton btnDoubler = styledButton(" DOUBLER", new Color(150, 200, 255), Color.BLACK);
    private final JButton btnAbandonner = styledButton(" ABANDONNER", new Color(255, 120, 120), Color.BLACK);
    private final JButton btnHistorique = styledButton(" HISTORIQUE", new Color(200, 160, 255), Color.BLACK);
    private final JButton btnQuitter = styledButton(" QUITTER", new Color(180, 180, 180), Color.BLACK);

    public PanelBoutons(BlackjackController controller) {
        setBackground(new Color(0, 80, 0));
        setLayout(new GridLayout(7, 1, 10, 10));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 215, 0), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        // Connecter les boutons au contrôleur
        btnLancer.addActionListener(e -> controller.lancerManche());
        btnTirer.addActionListener(e -> controller.tirer());
        btnRester.addActionListener(e -> controller.rester());
        btnDoubler.addActionListener(e -> controller.doubler());
        btnAbandonner.addActionListener(e -> controller.abandonner());
        btnHistorique.addActionListener(e -> controller.afficherHistorique());
        btnQuitter.addActionListener(e -> controller.quitter());

        add(btnLancer);
        add(btnTirer);
        add(btnRester);
        add(btnDoubler);
        add(btnAbandonner);
        add(btnHistorique);
        add(btnQuitter);

        setEnabledActions(false);
    }

    private JButton styledButton(String text, Color background, Color textColor) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(180, 45));
        button.setBackground(background);
        button.setForeground(textColor); // TEXTE TOUJOURS EN NOIR
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 15));
        button.setBorderPainted(true);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(background.darker().darker(), 3, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));

        // Couleurs pour les effets (plus claires au survol, plus foncées au clic)
        final Color originalBg = background;
        final Color hoverBg = brightness(background, 1.2f);  // 20% plus clair
        final Color pressBg = brightness(background, 0.8f);  // 20% plus foncé

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 215, 0), 3, true),
                        BorderFactory.createEmptyBorder(8, 15, 8, 15)
                    ));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalBg);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(background.darker().darker(), 3, true),
                    BorderFactory.createEmptyBorder(8, 15, 8, 15)
                ));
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

        return button;
    }

    /**
     * Ajuste la luminosité d'une couleur
     * @param color La couleur d'origine
     * @param factor Facteur (>1 = plus clair, <1 = plus foncé)
     * @return Nouvelle couleur
     */
    private Color brightness(Color color, float factor) {
        int r = Math.min(255, (int)(color.getRed() * factor));
        int g = Math.min(255, (int)(color.getGreen() * factor));
        int b = Math.min(255, (int)(color.getBlue() * factor));
        return new Color(r, g, b);
    }

    public void setEnabledActions(boolean enabled) {
        btnTirer.setEnabled(enabled);
        btnRester.setEnabled(enabled);
        btnDoubler.setEnabled(enabled);
        btnAbandonner.setEnabled(enabled);
        // Lancer, Historique et Quitter restent toujours activés
        btnLancer.setEnabled(true);
        btnHistorique.setEnabled(true);
        btnQuitter.setEnabled(true);
    }

    public void setDoublerEnabled(boolean enabled) {
        btnDoubler.setEnabled(enabled);
    }
}