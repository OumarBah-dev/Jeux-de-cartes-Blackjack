package controller;

import java.awt.event.*;
import cartes.*;
import view.*;

/**
 * Contrôleur permettant de déplacer une carte d'un paquet visible vers un autre paquet.
 * Utilisé pour les interactions de type "cliquer sur une carte pour la déplacer".
*/
public class ControleurChoixCarteVersPaquet extends MouseAdapter {
    private Paquet destination;
    private VuePaquetVisible vueSource;
    
    /**
     * Constructeur du contrôleur
     * @param vueSource La vue du paquet source (d'où proviennent les cartes)
     * @param destination Le paquet de destination
     */
    public ControleurChoixCarteVersPaquet(VuePaquetVisible vueSource, Paquet destination) {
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
     * @return La vue du paquet source
     */
    public VuePaquetVisible getVueSource() {
        return this.vueSource;
    }

    /**
     * Gère le clic de souris sur une carte
     * Déplace la carte cliquée vers le paquet de destination
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        // Calculer quel carte a été cliquée (chaque carte fait environ 80px de large avec espacement)
        int index = e.getX() / 80;
        
        // Vérifier que l'index est valide
        if (index >= 0 && index < vueSource.getPaquet().taille()) {
            // Retirer la carte du paquet source
            Carte carte = vueSource.getPaquet().retirerIndex(index);
            
            if (carte != null) {
                // Ajouter la carte au paquet de destination
                destination.ajouterDessus(carte);
                
                // Notifier la vue source pour mise à jour
                vueSource.modeleMisAJour(vueSource.getPaquet());
            }
        }
    }

    /**
     * Effet visuel au survol de la souris (optionnel)
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        vueSource.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    /**
     * Retour au curseur normal quand la souris quitte la zone
     */
    @Override
    public void mouseExited(MouseEvent e) {
        vueSource.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
    }
}