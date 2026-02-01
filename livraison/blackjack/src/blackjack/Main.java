package blackjack;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("   ♠ ♥ ♥  BIENVENUE AU JEU BLACKJACK  ♥ ♥ ♠");
        System.out.println("=".repeat(50) + "\n");

        System.out.println("Veuillez choisir le mode du jeu :");
        System.out.println("1 - Mode console");
        System.out.println("2 - Mode graphique");

        int choix;

        while (true) {
            System.out.println("Votre choix : ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Erreur : entrez un nombre (1 ou 2)");
                scanner.next();
                continue;
            }

            choix = scanner.nextInt();
            if (choix == 1 || choix == 2) break;
            System.out.println("Erreur : entrez 1 ou 2");
        }

        switch (choix) {
            case 1 -> MainClass.main(null);
            case 2 -> MainGUI.main(null);
        }

    }
}
