package blackjack;

import cartes.*;

/** 
 * Classe qui implement l'ensemble des methodes commun aux joueur
 *  le méthodes abstrait comme jouer() qui est specifique à chaque joueur
*/
public abstract class AbstractJoueur {
    private String nom;
    private Paquet main;
    private double solde;
    private double mise;
    private boolean aGagnee;

    /** Constructeur */
    public AbstractJoueur(String nom, Paquet main, double solde, boolean aGagnee) {
        this.nom = nom;
        this.main = main;
        this.solde = solde;
        this.aGagnee = aGagnee;
    }

    /** Accesseurs */
    public String getNom() {
        return this.nom;
    }

    public Paquet getMain() {
        return this.main;
    }
    
    public double getSolde() {
        return this.solde;
    }

    public double getMise() {
        return this.mise;
    }

    public void setMise(double mise) {
        this.mise = mise;
    }

    public boolean getAGagnee() {
        return this.aGagnee;
    }

    /** Méthode abstraite */
    public abstract void jouer(Blackjack jeu);

    /** Calcul du score du joueur en fonction de ses cartes  */
    public int calculerScore() {
        return main.calculerScore();
    }

    /** 
     * Ajoute la carte à la main du joueur
     * @param carte  la carte
    */
    public void recevoirCarte(Carte carte) {
        this.main.ajouterDessus(carte); 
    }

    /** 
     * La méthode miser permet de gérer la mise du joueur
     * @param mise la mise du joueur
    */
    public void miser(double mise) {
        if (mise > solde) {
            mise = solde;
        }
        this.mise = mise;
        solde -= mise;
    }

    /**
     * Calcul le solde du joueur
     * @param multiplicateur le multiplicateur
    */
    public void gagner(double multiplicateur) {
        double gains = mise * multiplicateur;  
        solde += gains; 
        mise = 0; 
    }

    /**
     * Remet la mise a 0.
    */
    public void perdre() {
        mise = 0;  
    }
}

