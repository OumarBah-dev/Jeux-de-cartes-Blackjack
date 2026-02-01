package cartes;

public class Main {
    public static void main(String[] args) {
        Carte carte1 = new Carte("as", "pique");
        
        carte1.toString();

        Paquet jeu32 = FactoryPaquet.creerJeu32();
        System.out.println("Jeu de 32 cartes : " + jeu32.taille());

        Paquet jeu52 = FactoryPaquet.creerJeu52();
        System.out.println("Jeu de 52 cartes : " + jeu52.taille());
    }

}
