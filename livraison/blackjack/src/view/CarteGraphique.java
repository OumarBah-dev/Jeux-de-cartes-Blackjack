package view;

import javax.swing.*;
import java.awt.*;
import cartes.Carte;

/**
 * Composant graphique pour afficher une carte de jeu
 */
public class CarteGraphique extends JComponent {
    private final Carte carte;
    private static final int W = 70;
    private static final int H = 100;

    public CarteGraphique(Carte carte) {
        this.carte = carte;
        setPreferredSize(new Dimension(W, H));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Ombre
        g.setColor(new Color(0, 0, 0, 50));
        g.fillRoundRect(3, 3, W - 1, H - 1, 12, 12);

        if (carte == null) {
            // Carte cachée (dos de carte)
            dessinerDosCartes(g);
            return;
        }

        // Fond blanc de la carte
        g.setColor(Color.WHITE);
        g.fillRoundRect(0, 0, W - 1, H - 1, 12, 12);

        // Bordure
        g.setColor(Color.DARK_GRAY);
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect(0, 0, W - 1, H - 1, 12, 12);

        String hauteur = carte.getHauteur();
        String couleur = carte.getCouleur();

        // Déterminer la couleur graphique
        Color texteColor = (couleur.equalsIgnoreCase("coeur") ||
                           couleur.equalsIgnoreCase("carreau"))
                ? new Color(210, 40, 40) : Color.BLACK;

        g.setColor(texteColor);

        // Symbole Unicode
        String symbole = switch (couleur.toLowerCase()) {
            case "coeur", "cœur" -> "♥";
            case "carreau" -> "♦";
            case "trèfle", "trefle" -> "♣";
            case "pique" -> "♠";
            default -> "?";
        };

        // Texte en haut à gauche
        Font font = new Font("Serif", Font.BOLD, 14);
        g.setFont(font);
        String text = hauteur + symbole;
        g.drawString(text, 8, 18);

        // Texte en bas à droite (inversé)
        Graphics2D g2 = (Graphics2D) g.create();
        g2.rotate(Math.toRadians(180), W / 2.0, H / 2.0);
        g2.drawString(text, 8, 18);
        g2.dispose();

        // Grand symbole centré
        g.setFont(font.deriveFont(36f));
        FontMetrics fm = g.getFontMetrics();
        int x = (W - fm.stringWidth(symbole)) / 2;
        int y = (fm.getAscent() - fm.getDescent()) / 2 + H / 2;
        g.drawString(symbole, x, y);
    }

    /**
     * Dessine le dos d'une carte (carte cachée)
     */
    private void dessinerDosCartes(Graphics2D g) {
        // Fond bleu foncé
        g.setColor(new Color(30, 60, 120));
        g.fillRoundRect(0, 0, W - 1, H - 1, 12, 12);

        // Bordure dorée
        g.setColor(new Color(200, 170, 0));
        g.setStroke(new BasicStroke(3f));
        g.drawRoundRect(0, 0, W - 1, H - 1, 12, 12);

        // Motif central - croix
        g.setColor(new Color(200, 170, 0, 100));
        g.setStroke(new BasicStroke(2f));

        // Croix en X
        g.drawLine(15, 15, W - 15, H - 15);
        g.drawLine(W - 15, 15, 15, H - 15);

        // Losange central
        int cx = W / 2;
        int cy = H / 2;
        int[] xPoints = {cx, cx + 15, cx, cx - 15};
        int[] yPoints = {cy - 20, cy, cy + 20, cy};
        g.drawPolygon(xPoints, yPoints, 4);

        // Motif décoratif dans les coins
        g.setFont(new Font("Serif", Font.BOLD, 12));
        g.setColor(new Color(200, 170, 0));
        g.drawString("?", 8, 18);
        g.drawString("?", W - 16, H - 8);
    }
}