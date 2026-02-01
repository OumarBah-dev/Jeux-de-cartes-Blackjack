package controller;

import java.awt.event.*;
import cartes.*;
import view.*;

/**
 * Contrôleur permettant de tirer une carte d'une pioche (paquet caché) 
 * vers un paquet de destination.
 * Utilisé pour simuler l'action de "piocher une carte".
*/
public class ControleurPiocheVersPaquet extends MouseAdapter {
    private Paquet destination;
    private VuePaquet vueSource;
    
    /**
     * Constructeur du contrôleur
     * @param vueSource La vue de la pioche (paquet source)
     * @param destination Le paquet de destination
     */
    public ControleurPiocheVersPaquet(VuePaquet vueSource, Paquet destination) {
        this.vueSource = vueSource;
        this.destination = destination;
        vueSource.addMouseListener(this);
    }

    /**
     * Retourne le paquet de destination
     * @return Le paquet de destination
     */
    public Paquet getDestination() {
        return this.destination;
    }
    
    /**
     * Retourne la vue source
     * @return La vue de la pioche
     */
    public VuePaquet getVueSource() {
        return this.vueSource;
    }

    /**
     * Gère le clic de souris sur la pioche
     * Tire une carte aléatoire et la place dans le paquet de destination
     */
    @Override 
    public void mouseClicked(MouseEvent event) {
        // Tirer une carte aléatoire du paquet source
        Carte carte = vueSource.getPaquet().tirerRandom();
        
        if (carte != null) {
            // Ajouter la carte en dessous du paquet de destination
            destination.ajouterDessous(carte);
            
            System.out.println("Carte piochée : " + carte);
        } else {
            System.out.println("La pioche est vide !");
        }
    }

    /**
     * Effet visuel au survol de la souris
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        if (vueSource.getPaquet().taille() > 0) {
            vueSource.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
    }

    /**
     * Retour au curseur normal
     */
    @Override
    public void mouseExited(MouseEvent e) {
        vueSource.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
    }

    /**
     * Feedback visuel lors du clic
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if (vueSource.getPaquet().taille() > 0) {
            // On pourrait ajouter une animation ou un effet sonore ici
            vueSource.repaint();
        }
    }
}