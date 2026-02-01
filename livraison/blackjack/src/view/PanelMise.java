package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelMise extends JPanel {
    private final JLabel lblBanque = new JLabel(" Banque: 1000000.00 €");
    private final JLabel lblMessage = new JLabel("Configurez la partie puis cliquez sur LANCER");
    private final JLabel lblInfos = new JLabel("");

    public PanelMise() {
        setBackground(new Color(0, 100, 0));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 215, 0), 2),
            new EmptyBorder(10, 10, 10, 10)
        ));
        setLayout(new BorderLayout(10, 5));

        // Style des labels
        lblMessage.setForeground(Color.WHITE);
        lblMessage.setFont(new Font("Arial", Font.BOLD, 14));
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);

        lblInfos.setForeground(new Color(255, 220, 120));
        lblInfos.setFont(new Font("Arial", Font.ITALIC, 12));
        lblInfos.setHorizontalAlignment(SwingConstants.CENTER);

        lblBanque.setForeground(new Color(255, 215, 0));
        lblBanque.setFont(new Font("Serif", Font.BOLD, 16));
        lblBanque.setHorizontalAlignment(SwingConstants.RIGHT);

        // Organisation
        JPanel panelCentre = new JPanel(new BorderLayout());
        panelCentre.setOpaque(false);
        panelCentre.add(lblMessage, BorderLayout.NORTH);
        panelCentre.add(lblInfos, BorderLayout.SOUTH);

        add(panelCentre, BorderLayout.CENTER);
        add(lblBanque, BorderLayout.EAST);
    }

    public void setMessage(String message) {
        lblMessage.setText(message);
    }

    public void setBanque(double solde) {
        lblBanque.setText(String.format(" Banque: %.2f €", solde));
    }

    public void afficherInfosInit(List<String> nomsJoueurs) {
        if (nomsJoueurs == null || nomsJoueurs.isEmpty()) {
            lblInfos.setText("");
        } else {
            lblInfos.setText("Joueurs: " + String.join(", ", nomsJoueurs) + " — Croupier inclus automatiquement");
        }
    }
}