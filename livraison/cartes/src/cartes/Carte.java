package cartes;

import java.util.HashMap;
import java.util.Map;

public class Carte {
    private String hauteur;
    private String couleur;
    private int points;
    private static final Map<String, Integer> valeurs = new HashMap<>();

    static {
        valeurs.put("as", 11);
        valeurs.put("valet", 10);
        valeurs.put("dame", 10);
        valeurs.put("reine", 10);
        valeurs.put("roi", 10);
    }

    /**
     * Constructeur de la carte.
     * @param hauteur La hauteur de la carte.
     * @param couleur La couleur de la carte.
    */
    public Carte(String hauteur, String couleur) {
        this.couleur = couleur;
        this.hauteur = hauteur;
        this.points = calculerPoints();
    }

    /*
     * Elle retourn l'ensemble des points
    */
    private int calculerPoints() {
        String height = hauteur.toLowerCase();

        if (valeurs.containsKey(height)) {
            return valeurs.get(height);
        }

        try {
            return Integer.parseInt(height);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    /*
     * Retourne l'ensemble des points
     * @return les points
    */
    public int getPoints() {
        return this.points;
    }


    /**
     * Retourne la hauteur de la carte.
     * @return La hauteur de la carte.
    */
    public String getHauteur() {
        return this.hauteur;
    }

    /**
     * Retourne la couleur de la carte.
     * @return La couleur de la carte.
    */
    public String getCouleur(){
        return this.couleur;
    }

    /**
     * Retourne une représentation sous forme de chaîne de la carte.
     * @return La description de la carte.
    */
    @Override
    public String toString() {
        return hauteur + " de " + couleur;
    }

}
