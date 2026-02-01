package blackjack;

import org.junit.*;
import static org.junit.Assert.*;

import cartes.*;

public class TestJoueur {

    private AbstractJoueur joueur;
    private Carte carte1;
    private Carte carte2;

    @Before
    public void testConstructeur() {
        joueur = new JoueurHumain("John Doe", new Paquet(), 100.0, false);
        carte1 = new Carte("As", "Coeur");
        carte2 = new Carte("Roi", "Pique");
    }

    @Test
    public void testInitialisationJoueur() {
        assertEquals("John Doe", joueur.getNom());
        assertEquals(100.0, joueur.getSolde(), 0.01);
        assertEquals(0.0, joueur.getMise(), 0.01);
        assertFalse(joueur.getAGagnee());
        assertEquals(0, joueur.getMain().taille());
    }

    @Test
    public void testRecevoirCarte() {
        joueur.recevoirCarte(carte1);
        assertEquals(1, joueur.getMain().taille());
        assertEquals(carte1, joueur.getMain().getCarte(0));
    }

    @Test
    public void testMiser() {
        joueur.miser(50.0);
        assertEquals(50.0, joueur.getMise(), 0.01);
        assertEquals(50.0, joueur.getSolde(), 0.01);

        // tenter de miser plus que le solde restant
        joueur.miser(200.0);
        assertEquals(0.0, joueur.getSolde(), 0.01);
    }

    @Test
    public void testGagner() {
        joueur.miser(50.0);
        joueur.gagner(2.0); // gagne 2x la mise
        assertEquals(150.0, joueur.getSolde(), 0.01); // 100 - 50 + (50*2)
        assertEquals(0.0, joueur.getMise(), 0.01);
    }

    @Test
    public void testPerdre() {
        joueur.miser(50.0);
        joueur.perdre();
        assertEquals(0.0, joueur.getMise(), 0.01);
        assertEquals(50.0, joueur.getSolde(), 0.01); // 100 - 50 + 0
    }

    @Test
    public void testCalculerScore() {
        joueur.recevoirCarte(carte1);
        joueur.recevoirCarte(carte2);
        assertEquals(21, joueur.calculerScore());
    }

    @Test
    public void testCalculerScoreAvecAs() {
        joueur.recevoirCarte(carte1); // As
        joueur.recevoirCarte(new Carte("7", "Carreau"));
        assertEquals(18, joueur.calculerScore());
    }
}
