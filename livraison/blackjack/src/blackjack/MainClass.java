package blackjack;

import java.util.*;
import cartes.*;

public class MainClass {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("               JEU BLACKJACK CONSOLE ");
        System.out.println("=".repeat(50) + "\n");

        // ======== Choix du type de paquet ========
        System.out.println("Choisissez le type de jeu :");
        System.out.println("1 - Jeu personnalisé");
        System.out.println("2 - Jeu de 32 cartes");
        System.out.println("3 - Jeu de 52 cartes");

        int choixJeu = 0;
     
        do {
            System.out.println("Votre choix : ");
            try {
                choixJeu = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Erreur : entrez un nombre entre 1 et 3");
                choixJeu = 0;
            }
        } while (choixJeu < 1 || choixJeu > 3);

        Paquet paquetChoisi = null;

        switch (choixJeu) {
            case 1:
                System.out.println("Nombre de couleurs : ");
                int nbCouleurs = lireInt(scanner, 5);

                System.out.println("Nombre de hauteurs : ");
                int nbHauteurs = lireInt(scanner, 10);
                paquetChoisi = FactoryPaquet.creerPaquetPerso(nbCouleurs, nbHauteurs);
                break;
            case 2:
                paquetChoisi = FactoryPaquet.creerJeu32();
                break;
            case 3:
                paquetChoisi = FactoryPaquet.creerJeu52();
                break;
        }

        // On passe ce paquet à Blackjack
        Blackjack blackjack = new Blackjack(paquetChoisi);
        initialiserJeu(blackjack, scanner);
        
        boolean continuer = true;
        int numeroPartie = 1;

        while (continuer) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("         PARTIE N°" + numeroPartie);
            System.out.println("=".repeat(50));

            // Vérifier si les joueurs ont encore de l'argent
            boolean joueursPeuventJouer = false;
            for (int i = 0; i < blackjack.getJoueurs().size(); i++) {
                if (blackjack.getJoueurs().get(i).getSolde() > 0) {
                    joueursPeuventJouer = true;
                    break;
                }
            }

            if (!joueursPeuventJouer) {
                System.out.println("\n❌ Tous les joueurs sont à court d'argent !");
                System.out.println("La partie est terminée.");
                break;
            }

            blackjack.lancerNouvellePartie(scanner);

            System.out.println("\n================= Soldes actuels =================");
            for (AbstractJoueur joueur : blackjack.getJoueurs()) {
                System.out.println(joueur.getNom() + " : " + joueur.getSolde() + "€");
            }
            System.out.println("Banque : " + blackjack.getBanque().getSolde() + "€ \n");

            System.out.println("\nUne nouvelle partie ? (O/N) : ");
            String reponse = scanner.nextLine().trim().toUpperCase();
            continuer = reponse.equals("O") || reponse.equals("OUI") ||
                        reponse.equals("Y") || reponse.equals("YES");

            numeroPartie++;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("           BILAN FINAL");
        System.out.println("=".repeat(50));
        blackjack.afficherResultats();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("       HISTORIQUE DES PARTIES");
        System.out.println("=".repeat(50));
        for (Partie partie : blackjack.getHistorique()) {
            System.out.println(partie.getResume());
        }

        scanner.close();
        System.out.println("\nMerci d'avoir joué ! À bientôt ! 👋");
    }

    /* ===========- Méthodes factorisées utiles =========- */
    /**
     * Méthode pour initialise le jeu.
     * @param blackjack le jeu blackjack 
     * @param scanner   le scanner pour capter les entrées
     */
    private static void initialiserJeu(Blackjack blackjack, Scanner scanner) {
        int nbJoueurs = 0;
        while (nbJoueurs < 2 || nbJoueurs > 3) {
            System.out.println("Combien de joueurs au total (2 ou 3, croupier inclus) ? ");
            try {
                nbJoueurs = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                nbJoueurs = 0;
            }
        }

        if (nbJoueurs == 2) {
            int choix;
            do {
                System.out.println("\nSouhaitez-vous jouer contre un humain ou une IA ?");
                System.out.println("1 - Humain");
                System.out.println("2 - IA");
                System.out.println("Votre choix : ");

                try {
                    choix = Integer.parseInt(scanner.nextLine().trim());
                    if (choix != 1 && choix != 2) {
                        System.out.println("Choix invalide !!!!!");
                    }
                } catch (NumberFormatException e) {
                    choix = 0;
                    System.out.println("Entrée invalide !!!!");
                }

            } while (choix != 1 && choix != 2);

            if (choix == 1) {
                JoueurHumain humain = creerJoueurHumain(scanner);
                blackjack.getJoueurs().add(humain);
            } else {
                JoueurIA ia = creerJoueurIA("IA");
                blackjack.getJoueurs().add(ia);
            }

        } else {
            JoueurHumain humain = creerJoueurHumain(scanner); 
            blackjack.getJoueurs().add(humain); 

            JoueurIA ia = creerJoueurIA("IA"); 
            blackjack.getJoueurs().add(ia);
        }

        System.out.println("\nLe croupier est ajouté automatiquement.\n");
    }


    /**
     * Méthode qui cree un joueur humain
     * @param scanner   le scanner qui reçoit les prompt
     * @return          un joueur humain.
    */
    private static JoueurHumain creerJoueurHumain(Scanner scanner) {
        System.out.println("\nNom du joueur humain : ");
        String nom = scanner.nextLine().trim();
        if (nom.isEmpty()) nom = "Joueur Humain";

        System.out.println("Entrez votre solde initial (€) : ");
        double solde = lireDouble(scanner, 100);

        System.out.println("Entrez votre mise de départ (€) : ");
        double mise = lireDouble(scanner, 10);

        JoueurHumain humain = new JoueurHumain(nom, new Paquet(), solde, false);
        humain.miser(mise);
        return humain;
    }

   
    /**
     * Méthode qui cree un joueur IA
     * @param nom  le nom du joueur IA
     * @return     un joueur IA.
    */
    private static JoueurIA creerJoueurIA(String nom) {
        return new JoueurIA(nom, new Paquet(), 100, new StrategieAdaptive());
    }

    /**
     * Permet de lire les entrées de l'utilisateur
     * @param scanner   le scanner 
     * @param defaut    la valeur par defaut
     * @return          la valeur saisi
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

    /**
     * Permet de lire les entrées de l'utilisateur
     * @param scanner   le scanner 
     * @param defaut    la valeur par defaut
     * @return          la valeur saisi
    */
    private static int lireInt(Scanner scanner, int defaut) {
        int valeur = defaut;
        try {
            valeur = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide, valeur par défaut utilisée : " + defaut);
        }
        return valeur;
    }
}
