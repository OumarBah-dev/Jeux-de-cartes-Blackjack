package cartes;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

// la classe factory permettant de créer des paquets de 32 ou 52 cartes 
public class FactoryPaquet {
    /**
     * Crée un paquet de 52 cartes
     * @return Un paquet de 52 cartes.
    */
    public static Paquet creerJeu52() {
        return creerJeu(true); 
    }

    /**
     * Crée un paquet de 32 cartes.
     * @return le paquet de 32 cartes.
    */
    public static Paquet creerJeu32() {
        return creerJeu(false);
    }

    /**
     * Crée un paquet de cartes selon la taille du jeu (52 ou 32 cartes).
     * @param jeuComplet S'il est vrai, crée un jeu de 52 cartes. Sinon, crée un jeu de 32 cartes.
     * @return Le paquet de cartes créé.
    */
    private static Paquet creerJeu(boolean jeuComplet) {
        Paquet paquet = new Paquet();

        String[] couleurs = {"Pique", "Trèfle", "Coeur", "Carreau"};

        String[] hauteurs52 = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valet", "Dame", "Roi"};
        String[] hauteurs32 = {"7", "8", "9", "10", "Valet", "Dame", "Roi", "As"};

        String[] hauteurs = jeuComplet ? hauteurs52 : hauteurs32;

        for (String couleur : couleurs) {
            for (String hauteur : hauteurs) {
                paquet.ajouterDessus(new Carte(hauteur, couleur));
            }
        }

        return paquet;
    }

   
    /**
     * Crée un paquet à partir de hauteurs et couleurs fournies
    */
    public static Paquet creerJeuPerso(String[] couleurs, String[] hauteurs) {
        Paquet paquet = new Paquet();
        for (String couleur : couleurs) {
            for (String hauteur : hauteurs) {
                paquet.ajouterDessus(new Carte(hauteur, couleur));
            }
        }
        return paquet;
    }

    /**
     * Crée un paquet personnalisé à partir de hauteurs et couleurs
    */
    public static Paquet creerPaquetPerso(int nbCouleurs, int nbHauteurs) {
        String[] couleursPossibles = {"Pique", "Trèfle", "Coeur", "Carreau", "Joker1", "Joker2"};
        String[] hauteursPossibles = {"As","2","3","4","5","6","7","8","9","10","Valet","Dame","Roi"};

        // Pour sécuriser pour ne pas dépasser les tableaux possibles
        nbCouleurs = Math.min(nbCouleurs, couleursPossibles.length);
        nbHauteurs = Math.min(nbHauteurs, hauteursPossibles.length);
        
        Random rand = new Random();
        Set<String> couleurs = new HashSet<>();
        Set<String> hauteurs = new HashSet<>();

        while (couleurs.size() < nbCouleurs) {
            couleurs.add(couleursPossibles[rand.nextInt(couleursPossibles.length)]);
        }

        while (hauteurs.size() < nbHauteurs) {
            hauteurs.add(hauteursPossibles[rand.nextInt(hauteursPossibles.length)]);
        }

        return FactoryPaquet.creerJeuPerso(
            couleurs.toArray(new String[0]),
            hauteurs.toArray(new String[0])
        );
    }

}
