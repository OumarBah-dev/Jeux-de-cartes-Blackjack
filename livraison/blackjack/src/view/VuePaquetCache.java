package view;

import java.awt.*;
import cartes.*;

/**
 * Vue pour afficher des cartes cachées (face verso).
 * Utilisée pour les cartes du croupier non encore révélées.
 */
public class VuePaquetCache extends VuePaquet {

    private static final int LARGEUR_CARTE = 70;
    private static final int HAUTEUR_CARTE = 100;
    private static final int ARRONDI = 12;
    private static final int DECALAGE = 2; // Décalage entre cartes empilées

    public VuePaquetCache(Paquet paquet) {
        super(paquet);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int nombre = paquet.taille();
        if (nombre == 0) return;

        int baseX = 20;
        int baseY = 20;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dessiner toutes les cartes empilées
        for (int i = 0; i < nombre; i++) {
            int offset = i * DECALAGE;
            dessinerCarteCachee(g2, baseX + offset, baseY + offset);
        }

        // Afficher le nombre de cartes
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        String texte = nombre + " carte" + (nombre > 1 ? "s" : "");
        FontMetrics fm = g2.getFontMetrics();
        int largeurTexte = fm.stringWidth(texte);
        
        // Fond semi-transparent pour le texte
        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRoundRect(baseX, baseY + HAUTEUR_CARTE + 5, largeurTexte + 10, 20, 5, 5);
        
        g2.setColor(Color.WHITE);
        g2.drawString(texte, baseX + 5, baseY + HAUTEUR_CARTE + 18);

        // Ajuster la taille du panel
        int totalWidth = baseX + LARGEUR_CARTE + (nombre * DECALAGE) + 10;
        int totalHeight = baseY + HAUTEUR_CARTE + 35;
        this.setPreferredSize(new Dimension(totalWidth, totalHeight));
    }

    /**
     * Dessine une carte cachée (dos de carte)
     */
    private void dessinerCarteCachee(Graphics2D g2, int x, int y) {
        // Ombre
        g2.setColor(new Color(0, 0, 0, 50));
        g2.fillRoundRect(x + 3, y + 3, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Fond bleu foncé
        g2.setColor(new Color(30, 60, 120));
        g2.fillRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Bordure dorée
        g2.setColor(new Color(200, 170, 0));
        g2.setStroke(new BasicStroke(3f));
        g2.drawRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Motif central - croix
        g2.setColor(new Color(200, 170, 0, 100));
        g2.setStroke(new BasicStroke(2f));
        
        // Croix en X
        g2.drawLine(x + 15, y + 15, x + LARGEUR_CARTE - 15, y + HAUTEUR_CARTE - 15);
        g2.drawLine(x + LARGEUR_CARTE - 15, y + 15, x + 15, y + HAUTEUR_CARTE - 15);
        
        // Losange central
        int cx = x + LARGEUR_CARTE / 2;
        int cy = y + HAUTEUR_CARTE / 2;
        int[] xPoints = {cx, cx + 15, cx, cx - 15};
        int[] yPoints = {cy - 20, cy, cy + 20, cy};
        g2.drawPolygon(xPoints, yPoints, 4);

        // Motif décoratif dans les coins
        g2.setFont(new Font("Serif", Font.BOLD, 12));
        g2.setColor(new Color(200, 170, 0));
        g2.drawString("?", x + 8, y + 18);
        g2.drawString("?", x + LARGEUR_CARTE - 16, y + HAUTEUR_CARTE - 8);
    }
}