package blackjack;

import java.util.*;
import cartes.*;

/**
 * La partie représente une manche de blackjack (l'historique)
*/
public class Partie {
    private int numero;
    private List<InfoJoueur> joueurs;
    private int scoreCroupier;
    private double soldeBanque;
    
    /** Classe interne pour sauvegarder l'état d'un joueur */
    private static class InfoJoueur {
        String nom;
        double miseInitiale;
        int scoreFinal;
        double soldeFinal;
        boolean aGagne;
        
        InfoJoueur(String nom, double mise, int score, double solde, boolean gagne) {
            this.nom = nom;
            this.miseInitiale = mise;
            this.scoreFinal = score;
            this.soldeFinal = solde;
            this.aGagne = gagne;
        }
    }

    public Partie(int numero, List<AbstractJoueur> joueurs, JoueurCroupier croupier, Banque banque) {
        this.numero = numero;
        this.joueurs = new ArrayList<>();
        this.scoreCroupier = croupier.calculerScore();
        // Le solde sera mis à jour après le calcul des résultats
        this.soldeBanque = 0;
    }
    
    /**
     * Ajoute l'information d'un joueur après le calcul des résultats
    */
    public void ajouterInfoJoueur(String nom, double mise, int score, double solde, boolean aGagne) {
        joueurs.add(new InfoJoueur(nom, mise, score, solde, aGagne));
    }
    
    /**
     * Met à jour le solde final de la banque après tous les calculs
    */
    public void setSoldeBanque(double solde) {
        this.soldeBanque = solde;
    }

    /** Accesseurs */
    public int getNumero() {
        return numero;
    }

    public int getScoreCroupier() {
        return scoreCroupier;
    }

    public double getSoldeBanque() {
        return soldeBanque;
    }

    /**
     * Retourne le nombre de joueurs (sans le croupier)
    */
    public int getNombreJoueurs() {
        return joueurs.size();
    }

    /**
     * Retourne le nom du joueur à l'index donné
    */
    public String getNomJoueur(int index) {
        if (index >= 0 && index < joueurs.size()) {
            return joueurs.get(index).nom;
        }
        return "";
    }

    /**
     * Retourne la mise du joueur à l'index donné
    */
    public double getMiseJoueur(int index) {
        if (index >= 0 && index < joueurs.size()) {
            return joueurs.get(index).miseInitiale;
        }
        return 0.0;
    }

    /**
     * Retourne le score du joueur à l'index donné
    */
    public int getScoreJoueur(int index) {
        if (index >= 0 && index < joueurs.size()) {
            return joueurs.get(index).scoreFinal;
        }
        return 0;
    }

    /**
     * Retourne le solde final du joueur à l'index donné
    */
    public double getSoldeJoueur(int index) {
        if (index >= 0 && index < joueurs.size()) {
            return joueurs.get(index).soldeFinal;
        }
        return 0.0;
    }

    /**
     * Retourne true si le joueur a gagné
    */
    public boolean aGagneJoueur(int index) {
        if (index >= 0 && index < joueurs.size()) {
            return joueurs.get(index).aGagne;
        }
        return false;
    }

    /**
     * Génère un résumé textuel de la partie
    */
    public String getResume() {
        StringBuilder sb = new StringBuilder();
        sb.append("🎲 Partie n°").append(numero).append("\n");

        for (InfoJoueur info : joueurs) {
            sb.append("  ").append(info.nom)
              .append(" - Mise: ").append(info.miseInitiale).append("€")
              .append(" - Score: ").append(info.scoreFinal);
            
            if (info.aGagne) {
                sb.append(" ✅ GAGNÉ");
            } else if (info.scoreFinal > 21) {
                sb.append(" 💥 BUST");
            } else {
                sb.append(" ❌ PERDU");
            }
            
            sb.append(" - Solde: ").append(info.soldeFinal).append("€");
            sb.append("\n");
        }

        sb.append("  Croupier - Score: ").append(scoreCroupier);
        if (scoreCroupier > 21) {
            sb.append(" 💥 BUST");
        }
        sb.append("\n");
        sb.append("  Banque: ").append(soldeBanque).append("€\n");
        return sb.toString();
    }
}