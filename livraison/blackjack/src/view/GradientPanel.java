package view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

/**
 * Panel avec un dégradé radial pour créer un effet de tapis de jeu
 */
public class GradientPanel extends JPanel 
{
    private final Color color1;
    private final Color color2;

    public GradientPanel(Color color1, Color color2) {
        this.color1 = color1;
        this.color2 = color2;
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Activer l'antialiasing pour un rendu plus lisse
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int width = getWidth();
        int height = getHeight();
        
        // Créer un dégradé radial du centre vers les bords
        Point2D center = new Point2D.Float(width / 2f, height / 2f);
        float radius = Math.max(width, height);
        float[] dist = {0.0f, 1.0f};
        Color[] colors = {color1, color2};
        
        RadialGradientPaint gp = new RadialGradientPaint(center, radius, dist, colors);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);
    }
}