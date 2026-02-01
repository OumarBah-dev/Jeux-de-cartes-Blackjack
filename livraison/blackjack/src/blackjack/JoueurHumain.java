package blackjack;

import java.util.*;
import cartes.*;

public class JoueurHumain extends AbstractJoueur {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Constructeur pour le joueur Humain
     * @param nom       le nom de joueur   
     * @param main      la main du joueur
     * @param solde     le solde du joueur
     * @param aGagnee   le booleen aGagnee
    */
    public JoueurHumain(String nom, Paquet main, double solde, boolean aGagnee) {
        super(nom, main, solde, false);
    }

    /** 
     * La méthode du jeu pour le joueur Humain
     * @param jeu le jeu blackjack
    */
    @Override
    public void jouer(Blackjack jeu) {
        System.out.println("\nTour de : " + getNom());
        System.out.println("Votre main : " + getMain());

        // Si pas de mise initiale, demander au joueur
        if (getMise() == 0) {
            System.out.println("Entrez votre mise pour cette partie (max " + getSolde() + "€) : ");
            double mise = lireDouble(scanner, Math.min(10, getSolde()));
            miser(Math.min(mise, getSolde()));
            System.out.println(getNom() + " mise : " + getMise() + "€");
        }

        boolean tourFini = false;

        while (!tourFini && getMain().calculerScore() < 21) {
            System.out.println("Score actuel : " + getMain().calculerScore());
            System.out.println("T = TIRER / R = RESTER / D = DOUBLER : ");
            char choix = Character.toUpperCase(scanner.next().charAt(0));

            switch (choix) {
                case 'R':
                    System.out.println(getNom() + " reste sur sa main.");
                    tourFini = true;
                    break;

                case 'T':
                    Carte carte = jeu.getPaquetPrincipal().tirerRandom();
                    recevoirCarte(carte);
                    System.out.println(getNom() + " tire : " + carte);
                    if (getMain().calculerScore() > 21) {
                        System.out.println("BUST ! Score : " + getMain().calculerScore());
                        tourFini = true;
                    }
                    break;

                case 'D':
                    // Doubler la mise si le joueur a assez de solde
                    if (getSolde() >= getMise()) {
                        miser(getMise()); // ajoute la mise actuelle
                        System.out.println(getNom() + " double sa mise à " + getMise() + "€");
                        // tirer exactement une carte et terminer le tour
                        Carte carteDouble = jeu.getPaquetPrincipal().tirerRandom();
                        recevoirCarte(carteDouble);
                        System.out.println(getNom() + " tire : " + carteDouble);
                        tourFini = true;
                    } else {
                        System.out.println("Solde insuffisant pour doubler !");
                    }
                    break;

                default:
                    System.out.println("Option invalide, recommencez !");
            }
        }
    }

    @Override
    public void perdre() {
        super.perdre();
    }

    /**
     * Lecture sécurisée d’un double
    */
    private static double lireDouble(Scanner scanner, double defaut) {
        double valeur = defaut;
        try {
            valeur = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide, valeur par défaut utilisée : " + defaut + "€");
        }
        return valeur;
    }

    public void demanderMiseNouvellePartie(Scanner scanner) {
        System.out.println("\n" + getNom() + ", votre solde : " + getSolde() + "€");
        System.out.println("Mise actuelle : " + getMise() + "€");
        System.out.println("Voulez-vous changer votre mise pour cette partie ? (O/N) : ");
        String reponse = scanner.nextLine().trim().toUpperCase();

        if (reponse.equals("O") || reponse.equals("OUI") || reponse.equals("Y")) {
            System.out.println("Entrez votre nouvelle mise (max " + getSolde() + "€) : ");
            double nouvelleMise = lireDouble(scanner, getMise());
            setMise(Math.min(nouvelleMise, getSolde()));
            System.out.println("Nouvelle mise : " + getMise() + "€");
        } else {
            System.out.println("Votre mise précédente est conservée : " + getMise() + "€");
        }
    }

}
