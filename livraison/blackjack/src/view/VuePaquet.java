package view;

import javax.swing.*;
import java.awt.*;
import observer.*;
import cartes.*;

/**
 * Classe abstraite de base pour toutes les vues de paquets de cartes.
 * Implémente le pattern Observer pour la mise à jour automatique.
 */
public abstract class VuePaquet extends JPanel implements EcouteurModele {
    protected Paquet paquet;

    /**
     * Constructeur de la vue de paquet
     * @param paquet Le paquet de cartes à afficher
     */
    public VuePaquet(Paquet paquet) {
        this.paquet = paquet;
        this.paquet.ajoutEcouteur(this);
        this.setPreferredSize(new Dimension(800, 250));
        this.setOpaque(false); // Fond transparent pour s'intégrer au tapis vert
    }

    /**
     * Retourne le paquet associé à cette vue
     * @return Le paquet de cartes
     */
    public Paquet getPaquet() {
        return this.paquet;
    }

    /**
     * Méthode appelée automatiquement quand le modèle (paquet) change
     * @param object L'objet qui a changé
     */
    @Override
    public void modeleMisAJour(Object object) {
        repaint(); // Redessine la vue si le paquet change
    }
}