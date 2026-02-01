package blackjack;

import cartes.*;
import java.util.*;

/**
 * La classe Blackjack gère la logique du jeu, l'initialisation, la distribution des cartes, 
 * les tours des joueurs et du croupier, et la détermination du gagnant.
 */
public class Blackjack implements BlackjackInterface 
{
    private Paquet paquetPrincipal;
    private JoueurCroupier croupier;
    private Banque banque;
    private List<AbstractJoueur> joueurs;
    private List<Partie> historiqueParties = new ArrayList<>();
    private int numeroPartie = 1;

    /** Constructeur avec un paquet */
    public Blackjack(Paquet paquet) {
        this.paquetPrincipal = paquet;
        this.paquetPrincipal.melanger(); 
        this.joueurs = new ArrayList<>();
        this.banque = new Banque(1000000);
        this.croupier = new JoueurCroupier("Joueur Croupier", new Paquet(), 0, false);
    }

    public JoueurCroupier getCroupier() {
        return croupier;
    }

    public int getNumeroPartie() {
        return numeroPartie;
    }

    public void incrementerNumeroPartie() {
        numeroPartie++;
    }

    /** Constructeur par défaut */
    public Blackjack() {
        this(FactoryPaquet.creerJeu52());
    }

    /**
     * Retourne la valeur de la carte visible du croupier.
    */
    public int getCarteVisibleCroupier() {
        if (croupier.getMain().taille() > 0 && croupier.getMain().getCarte(0) != null) {
            return croupier.getMain().getCarte(0).getPoints();
        }
        return 0;
    }

    /**
     * Lance une nouvelle partie.
    */
    public void lancerNouvellePartie(Scanner scanner) {
        for (AbstractJoueur joueur : joueurs) {
            joueur.getMain().vider();
        }
        croupier.getMain().vider();

        distribuerCartes();

        for (AbstractJoueur joueur : joueurs) {
            if (joueur instanceof JoueurHumain) {
                ((JoueurHumain) joueur).demanderMiseNouvellePartie(scanner);
            } else if (joueur instanceof JoueurIA) {
                // Mise automatique pour IA
                double miseIA = Math.min(10, joueur.getSolde());
                joueur.miser(miseIA);
                System.out.println(joueur.getNom() + " mise : " + miseIA + "€");
            }
        }

        System.out.println("\n================ Mains initiales ================");
        for (AbstractJoueur joueur : joueurs) {
            System.out.println(joueur.getNom() + " : " + joueur.getMain() + " (score: " + joueur.calculerScore() + ")");
        }
        System.out.println("Croupier montre : " + croupier.getMain().getCarte(0) + " et une carte cachée");

        // Tour des joueurs
        for (AbstractJoueur joueur : joueurs) {
            if (joueur.calculerScore() < 21) {  
                joueur.jouer(this); 
            }
        }

        croupier.jouer(this);

        // Créer la partie pour l'historique et calculer le resultat
        Partie partie = new Partie(numeroPartie++, joueurs, croupier, banque);
        calculerResultats(partie);
        historiqueParties.add(partie);
    }

    public List<Partie> getHistorique() {
        return historiqueParties;
    }
    /**
      * Distribue les cartes aux joueurs et au croupier.
      * Recrée automatiquement le paquet s'il est vide.
    */
    @Override
    public void distribuerCartes() 
    {
        int cartesNecessaires = (joueurs.size() + 1) * 2;
        // Vérifier si le paquet a assez de cartes
        if (paquetPrincipal.taille() < cartesNecessaires) 
        {
           System.out.println("Paquet insuffisant (" + paquetPrincipal.taille() + " cartes)");
           System.out.println("Recréation d'un nouveau paquet...");
           paquetPrincipal = FactoryPaquet.creerJeu52();
           paquetPrincipal.melanger();
           System.out.println("Nouveau paquet créé : " + paquetPrincipal.taille() + " cartes");
        }
        // Distribution des cartes aux joueurs
        for (AbstractJoueur joueur : joueurs) 
        {
            Carte c1 = paquetPrincipal.tirerRandom();
            Carte c2 = paquetPrincipal.tirerRandom();

            if (c1 != null) 
            {
               joueur.recevoirCarte(c1);
            } 
            else 
            {
               System.err.println("Erreur : Impossible de tirer la première carte pour " + joueur.getNom());
            }
            if (c2 != null) {
                joueur.recevoirCarte(c2);
            } 
            else 
            {
               System.err.println("Erreur : Impossible de tirer la deuxième carte pour " + joueur.getNom());
            }
        }
        // Distribution au croupier
        Carte cc1 = paquetPrincipal.tirerRandom();
        Carte cc2 = paquetPrincipal.tirerRandom();
        if (cc1 != null) 
        {
           croupier.recevoirCarte(cc1);
        } 
        else 
        {
           System.err.println("Erreur : Impossible de tirer la première carte pour le croupier");
        }
        if (cc2 != null) 
        {
           croupier.recevoirCarte(cc2);
        } 
        else 
        {
           System.err.println("Erreur : Impossible de tirer la deuxième carte pour le croupier");
        }
        System.out.println("Distribution terminée. Cartes restantes : " + paquetPrincipal.taille());
    }

    /**
     * Gère le tour des joueurs et du croupier.
    */
    @Override
    public void jouerTour() {
        for (AbstractJoueur joueur : joueurs) {
            if (joueur.calculerScore() < 21) { 
                joueur.jouer(this);
            }
        }
        croupier.jouer(this);
    }

    /**
     * Calcule les résultats et distribue les gains/pertes.
    */
    public void calculerResultats(Partie partie) {
        System.out.println("\n=================== Résultats ===================");
        
        int scoreCroupier = croupier.calculerScore();
        System.out.println("Croupier : " + croupier.getMain() + " (score: " + scoreCroupier + ")");
        
        for (AbstractJoueur joueur : joueurs) {
            int scoreJoueur = joueur.calculerScore();
            double mise = joueur.getMise();
            boolean aGagne = false;
            
            System.out.println("\n" + joueur.getNom() + " : score = " + scoreJoueur);
            
            if (scoreJoueur > 21) {
                // Le joueur a perdu
                banque.ajouter(mise);
                System.out.println("La banque reçoit : +" + mise + "€ |:) Nouveau solde = " + banque.getSolde());
                joueur.perdre();
            } else if (scoreCroupier > 21 || scoreJoueur > scoreCroupier) {
                // Le croupier a perdu, le joueur gagne
                banque.retirer(mise);
                joueur.gagner(2);
                System.out.println("La banque paie : -" + mise + "€ |:) Nouveau solde = " + banque.getSolde());
                aGagne = true;
            } else if (scoreJoueur == scoreCroupier) {
                // Égalité - le joueur récupère sa mise
                joueur.gagner(1);
                aGagne = false; 
            } else {
                // Le croupier gagne
                banque.ajouter(mise);
                joueur.perdre();
                System.out.println("La banque reçoit : +" + mise + "€ |:) Nouveau solde = " + banque.getSolde());
            }
            
            // Enregistrer dans l'historique si la partie existe
            if (partie != null) {
                partie.ajouterInfoJoueur(joueur.getNom(), mise, scoreJoueur, joueur.getSolde(), aGagne);
            }
        }
        
        // Mettre à jour le solde final de la banque dans l'historique
        if (partie != null) {
            partie.setSoldeBanque(banque.getSolde());
        }
    }
    
    /**
     * Calcule les résultats et distribue les gains/pertes (version sans historique).
    */
    public void calculerResultats() {
        calculerResultats(null);
    }

    /**
     * Calcule les scores des joueurs et du croupier.
    */
    @Override
    public void calculerScores() {
        System.out.println("\n================== Scores actuels ==================");

        for (AbstractJoueur joueur : joueurs) {
            int score = joueur.calculerScore();
            System.out.println(joueur.getNom() + " a un score de " + score);
        }

        int scoreCroupier = croupier.calculerScore();
        System.out.println("Le croupier a un score de " + scoreCroupier);
    }

    /**
     * Affiche les résultats de la partie.
    */
    @Override
    public void afficherResultats() {
        for (AbstractJoueur joueur : joueurs) {
            System.out.println(" - Solde de " + joueur.getNom() + " : " + joueur.getSolde() + "€");
        }
        System.out.println(" - Solde de la banque : " + banque.getSolde() + "€");
    }

    /**
     * Détermine le gagnant entre les joueurs et le croupier.
    */
    @Override
    public AbstractJoueur getGagnant() {
        AbstractJoueur gagnant = null;
        int meilleurScore = 0;

        for (AbstractJoueur joueur : joueurs) {
            int score = joueur.calculerScore();
            if (score <= 21 && score > meilleurScore) {
                meilleurScore = score;
                gagnant = joueur;
            }
        }

        int scoreCroupier = croupier.calculerScore();
        if (scoreCroupier <= 21 && scoreCroupier > meilleurScore) {
            gagnant = croupier;
        }

        return gagnant;
    }

    public Paquet getPaquetPrincipal() {
        return paquetPrincipal;
    }

    public void setCroupier(JoueurCroupier croupier) {
        this.croupier = croupier;
    }
    
    public List<AbstractJoueur> getJoueurs() {
        return joueurs;
    }
    
    public Banque getBanque() {
        return banque;
    }
    public  void setPaquetPrincipal(Paquet paquet) {
        this.paquetPrincipal = paquet;
    }
}