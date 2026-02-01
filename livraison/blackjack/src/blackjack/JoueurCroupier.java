package blackjack;

import cartes.*;

public class JoueurCroupier extends AbstractJoueur
{
    /**
     * Constructeur pour le joueur Croupier
     * @param nom       le nom de joueur   
     * @param main      la main du joueur
     * @param solde     le solde du joueur
     * @param aGagnee   le booleen aGagnee
    */
    public JoueurCroupier(String nom, Paquet main, double solde, boolean aGagnee) {
        super(nom, main, solde, aGagnee);
    }

    /** 
     * La méthode du jeu pour le croupier
     * @param jeu le jeu blackjack
    */
    @Override
    public void jouer(Blackjack jeu) {
        System.out.println("\n🎩 Tour du croupier......");
        System.out.println("Croupier révèle : " + getMain());
        
        if (getMise() == 0) {
            miser(Math.min(10, getSolde())); 
        }

        // Le croupier tire tant qu'il a moins de 17
        while (getMain().calculerScore() < 17) {
            // Vérifier si le paquet est vide
            if (jeu.getPaquetPrincipal().estVide()) {
                System.err.println("Le paquet est vide ! Recréation d'un nouveau paquet...");
                Paquet nouveauPaquet = FactoryPaquet.creerJeu52();
                nouveauPaquet.melanger();
                jeu.setPaquetPrincipal(nouveauPaquet);
                System.out.println(" Nouveau paquet créé : " + nouveauPaquet.taille() + " cartes");
            }
            
            Carte carte = jeu.getPaquetPrincipal().tirerRandom();
            
            if (carte != null) {
                recevoirCarte(carte);
                System.out.println("Croupier tire : " + carte);
            } else {
                System.err.println(" Erreur : Impossible de tirer une carte pour le croupier !");
                break;
            }
        }

        int score = getMain().calculerScore();
        if (score > 21) {
            System.out.println("Croupier a dépassé 21 avec un score de : " + score);
        } else {
            System.out.println("Croupier reste avec un score de : " + score);
        }
    }
}