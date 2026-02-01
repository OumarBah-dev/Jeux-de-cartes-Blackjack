package view;

import java.awt.*;
import cartes.*;

/**
 * Vue pour afficher un paquet de cartes visibles.
 * Les cartes sont disposées horizontalement avec leurs valeurs affichées.
 */
public class VuePaquetVisible extends VuePaquet {

    private static final int LARGEUR_CARTE = 70;
    private static final int HAUTEUR_CARTE = 100;
    private static final int ARRONDI = 12;
    private static final int ESPACEMENT = 80;

    public VuePaquetVisible(Paquet paquet) {
        super(paquet);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        // Anti-aliasing pour un rendu plus lisse
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int x = 10;
        int y = 10;

        for (Carte carte : paquet.getCartes()) {
            dessinerCarte(g2, carte, x, y);
            x += ESPACEMENT;
        }

        // Ajuster la taille préférée du panel
        this.setPreferredSize(new Dimension(Math.max(x + 10, 100), HAUTEUR_CARTE + 30));
    }

    /**
     * Dessine une carte individuelle
     */
    private void dessinerCarte(Graphics2D g2, Carte carte, int x, int y) {
        // Ombre portée
        g2.setColor(new Color(0, 0, 0, 50));
        g2.fillRoundRect(x + 4, y + 4, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Déterminer la couleur de la carte
        Color couleurCarte = getCouleurCarte(carte.getCouleur());
        
        // Fond blanc de la carte
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Bordure noire
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(x, y, LARGEUR_CARTE, HAUTEUR_CARTE, ARRONDI, ARRONDI);

        // Dessiner la hauteur en haut
        g2.setColor(couleurCarte);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        FontMetrics fm = g2.getFontMetrics();
        String hauteur = carte.getHauteur();
        int largeurTexte = fm.stringWidth(hauteur);
        g2.drawString(hauteur, x + (LARGEUR_CARTE - largeurTexte) / 2, y + 25);

        // Dessiner le symbole de la couleur au centre
        g2.setFont(new Font("Arial", Font.BOLD, 28));
        String symbole = getSymboleCouleur(carte.getCouleur());
        largeurTexte = g2.getFontMetrics().stringWidth(symbole);
        g2.drawString(symbole, x + (LARGEUR_CARTE - largeurTexte) / 2, y + HAUTEUR_CARTE / 2 + 10);

        // Dessiner les points en bas
        g2.setFont(new Font("Arial", Font.PLAIN, 11));
        String points = carte.getPoints() + " pts";
        largeurTexte = g2.getFontMetrics().stringWidth(points);
        g2.setColor(Color.DARK_GRAY);
        g2.drawString(points, x + (LARGEUR_CARTE - largeurTexte) / 2, y + HAUTEUR_CARTE - 8);
    }

    /**
     * Retourne la couleur appropriée selon la couleur de la carte
     */
    private Color getCouleurCarte(String couleur) {
        couleur = couleur.toLowerCase();
        // Cartes rouges
        if (couleur.contains("cœur") || couleur.contains("coeur") || 
            couleur.contains("carreau")) {
            return new Color(200, 0, 0);
        }
        // Cartes noires
        return new Color(0, 0, 0);
    }

    /**
     * Retourne le symbole Unicode de la couleur
     */
    private String getSymboleCouleur(String couleur) {
        couleur = couleur.toLowerCase();
        if (couleur.contains("pique")) {
            return "♠";
        } else if (couleur.contains("cœur") || couleur.contains("coeur")) {
            return "♥";
        } else if (couleur.contains("carreau")) {
            return "♦";
        } else if (couleur.contains("trèfle") || couleur.contains("trefle")) {
            return "♣";
        }
        // Par défaut, première lettre en majuscule
        return couleur.substring(0, 1).toUpperCase();
    }
}