package blackjack;

import org.junit.*;

import blackjack.StrategieAdaptive;

import static org.junit.Assert.*;
import java.util.*;
import cartes.*;

public class TestBlackjack {

    private Blackjack blackjack;
    private JoueurHumain joueur1;
    private JoueurIA joueur2;
    private JoueurCroupier croupier;

    @Before
    public void testConstructeur() {
        // Paquet fixe pour éviter le hasard
        Paquet paquet = new Paquet();
        paquet.ajouterDessous(new Carte("As", "Pique"));
        paquet.ajouterDessous(new Carte("10", "Carreau"));
        paquet.ajouterDessous(new Carte("Roi", "Coeur"));
        paquet.ajouterDessous(new Carte("8", "Trèfle"));

        blackjack = new Blackjack(paquet);

        joueur1 = new JoueurHumain("John", new Paquet(), 100.0, false);
        joueur2 = new JoueurIA("Doe", new Paquet(), 100.0, new StrategieAdaptive());
        croupier = new JoueurCroupier("Croupier", new Paquet(), 0, false);

        blackjack.getJoueurs().add(joueur1);
        blackjack.getJoueurs().add(joueur2);
        blackjack.setCroupier(croupier);
    }

    @Test
    public void testInitialisation() {
        assertNotNull(blackjack.getPaquetPrincipal());
        assertNotNull(blackjack.getBanque());
        assertEquals(2, blackjack.getJoueurs().size());
        assertEquals(0, croupier.getMain().taille());
    }

    @Test
    public void testDistribuerCartes() {
        blackjack.distribuerCartes();

        for (AbstractJoueur jouer : blackjack.getJoueurs()) {
            assertEquals(2, jouer.getMain().taille());
        }
        assertEquals(2, croupier.getMain().taille());
    }

    @Test
    public void testGetCarteVisibleCroupier() {
        croupier.recevoirCarte(new Carte("Roi", "Pique"));
        croupier.recevoirCarte(new Carte("7", "Carreau"));
        blackjack.setCroupier(croupier);

        int points = blackjack.getCarteVisibleCroupier();
        assertEquals(7, points); 
    }

    @Test
    public void testCalculerResultats_JoueurGagne() {
        joueur1.getMain().vider();
        joueur2.getMain().vider();
        croupier.getMain().vider();

        joueur1.miser(50.0);

        joueur1.getMain().ajouterDessus(new Carte("Roi", "Pique"));
        joueur1.getMain().ajouterDessus(new Carte("Valet", "Carreau")); // Score = 20

        croupier.getMain().ajouterDessus(new Carte("10", "Trèfle"));
        croupier.getMain().ajouterDessus(new Carte("8", "Cœur")); // Score = 18

        Banque banque = blackjack.getBanque();
        double soldeInitial = banque.getSolde();

        Partie partie = new Partie(1, blackjack.getJoueurs(), croupier, banque);
        blackjack.calculerResultats(partie);

        assertTrue(partie.getResume().contains("GAGNÉ"));
        assertTrue(banque.getSolde() < soldeInitial);
    }


    @Test
    public void testCalculerResultats_JoueurPerd() {
        joueur1.getMain().ajouterDessus(new Carte("Roi", "Pique"));
        joueur1.getMain().ajouterDessus(new Carte("Valet", "Carreau"));
        joueur1.getMain().ajouterDessus(new Carte("10", "Trèfle")); // >21
        joueur1.miser(50.0);

        croupier.getMain().ajouterDessus(new Carte("8", "Carreau"));
        croupier.getMain().ajouterDessus(new Carte("9", "Trèfle"));

        double solde = blackjack.getBanque().getSolde();

        Partie partie = new Partie(1, blackjack.getJoueurs(), croupier, blackjack.getBanque());
        blackjack.calculerResultats(partie);

        assertTrue(partie.getResume().contains("💥 BUST"));
        assertTrue(blackjack.getBanque().getSolde() > solde);
    }

    @Test
    public void testGetGagnant() {
        joueur1.getMain().ajouterDessus(new Carte("Roi", "Pique"));
        joueur1.getMain().ajouterDessus(new Carte("Valet", "Carreau")); // 20

        joueur2.getMain().ajouterDessus(new Carte("10", "Trèfle"));
        joueur2.getMain().ajouterDessus(new Carte("7", "Cœur")); // 17

        croupier.getMain().ajouterDessus(new Carte("8", "Pique"));
        croupier.getMain().ajouterDessus(new Carte("8", "Carreau")); // 16

        blackjack.setCroupier(croupier);

        AbstractJoueur gagnant = blackjack.getGagnant();
        assertEquals("John", gagnant.getNom());
    }

    @Test
    public void testHistoriqueParties() {
        Partie partie = new Partie(1, blackjack.getJoueurs(), croupier, blackjack.getBanque());
        blackjack.getHistorique().add(partie);

        assertEquals(1, blackjack.getHistorique().size());
        assertEquals(partie, blackjack.getHistorique().get(0));
    }
}
