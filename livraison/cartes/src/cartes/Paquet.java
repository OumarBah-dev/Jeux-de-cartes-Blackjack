package cartes;

import java.util.*;

import observer.*;

/*
 * La classe qui gere la logique du jeu.
*/ 
public class Paquet extends AbstractModeleEcoutable {
    private List<Carte> cartes;

    /**
     * Crée un paquet vide.
    */
    public Paquet() {
        this.cartes = new ArrayList<>();
    }

    /**
     * Ajoute une carte a la fin du paquet.
     * @param carte La carte à ajouter.
    */
    public void ajouterDessus(Carte carte) {
        cartes.add(0, carte);
        notifier();
    }

    /**
     * Ajoute une carte au debut du paquet.
     * @param carte La carte à ajouter.
    */
    public void ajouterDessous(Carte carte) {
        cartes.add(carte);
        notifier();
    }

    /**
     * Retire une carte au debut du paquet.
     * @return La première carte, null si le paquet est vide
    */
    public Carte retirerPremiere() {
        if (cartes.isEmpty()) return null;
        Carte carte = cartes.remove(0); // cartes.size() - 1
        notifier();
        return carte;
    }

    /**
     * Retire et retourne la carte à l’index donné.
     * @param index L’index de la carte à retirer.
     * @return La première carte, ou null si le paquet est vide.
    */
    public Carte retirerIndex(int index) {
        if (index < 0 || index >= cartes.size()) return null;
        Carte carte = cartes.remove(index);
        notifier();
        return carte;
    }

    /**
     * Mélange les cartes du paquet aléatoirement.
    */
    public void melanger() {
        Random rand = new Random();
        for (int i = cartes.size() - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            // on échange cartes[i] et cartes[j]
            Carte temp = cartes.get(i);
            cartes.set(i, cartes.get(j));
            cartes.set(j, temp);
        }
        notifier();
    }


    /**
     * Retire et retourne une carte choisie aléatoirement.
     * @return La carte retirée, ou null si le paquet est vide.
    */
    public Carte tirerRandom() {
        if (cartes.isEmpty()) {
            System.out.println("Le paquet est vide ! Aucun tirage possible.");
            return null;
        }

        Random rand = new Random();
        int index = rand.nextInt(cartes.size());
        Carte carte = cartes.remove(index);  
        if (carte == null) {
            System.out.println("Erreur : une carte tirée est null !");
        }
        notifier();  
        return carte;  
    }

    /**
     * Calcule le score
     * @return le score
    */
    public int calculerScore() {
        int score = 0;
        int asCount = 0;

        for (Carte carte : cartes) {
            if (carte == null) {
                System.out.println("Erreur : une carte est null dans le paquet !");
                continue;  // Passer à la carte suivante si la carte est null
            }
            score += carte.getPoints();
            if (carte.getHauteur().equals("As")) {
                asCount++;
            }
        }

        while (score > 21 && asCount > 0) {
            score -= 10;
            asCount--;
        }

        return score;
    }

    /**
     * Détecte une main molle, qui permet au joueur IA de prendre des 
     * décisions inteligente.
     * 
     * @return TRUE si on compte AS comme 11 se FALSE sinon
    */
    public boolean contientAsCompte11() {
        int score = 0;
        int asCount = 0;
        for (Carte carte : cartes) {
            if (carte.getHauteur().trim().equalsIgnoreCase("As")) {
                asCount++;
                score += 1;
            } else {
                score += carte.getPoints();
            }
        }
        return asCount > 0 && score + 10 <= 21;
    }


    /**
     * Coupe le paquet aléatoirement, sauf s’il a 6 cartes ou moins.
    */
    public void couper() {
        if (cartes.size() <= 6) return; 
        Random rand = new Random();
        int index = 3 + rand.nextInt(cartes.size() - 6);

        List<Carte> haut = new ArrayList<>();
        List<Carte> bas = new ArrayList<>();

        for (int i = 0; i < index; i++) {
            haut.add(cartes.get(i));
        }
        
        // ou faire "cartes.subList(index, cartes.size())"
        for (int i = index; i < cartes.size(); i++) {
            bas.add(cartes.get(i));
        }

        cartes.clear();
        cartes.addAll(bas);
        cartes.addAll(haut);

        notifier();
    }


    /**
     * Retourne le nombre de cartes.
     * @return La taille du paquet.
    */
    public int taille() {
        return cartes.size();
    }

    /**
     * Vérifie si le paquet est vide.
     * @return true si le paquet est vide, sinon false.
    */
    public boolean estVide() {
        return cartes.isEmpty();
    }


    public void vider() {
        cartes.clear();
    }

    /**
     * Retourne la liste des cartes du paquet.
     * @return Les cartes du paquet.
    */
    public List<Carte> getCartes() {
        return cartes;
    }

    /**
     * Retourne une représentation du paquet.
     * @return Une chaîne représentant le paquet.
    */
    @Override
    public String toString() {
        return cartes.toString();
    }

    /**
     * Chercher la carte avec l'index
     * 
     * @param index l'indice de la carte
     * @return la carte concerné
     */
    public Carte getCarte(int index) {
        return cartes.get(index);
    }

}
