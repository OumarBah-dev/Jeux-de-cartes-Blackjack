package cartes;

import org.junit.*;
import static org.junit.Assert.*;

import cartes.*;

public class TestPaquet {

    private Paquet paquet;
    private Carte carteAs, carteRoi, carte10;

    @Before
    public void testConstructeur() {
        paquet = new Paquet();
        carteAs = new Carte("As", "Pique");
        carteRoi = new Carte("Roi", "Trèfle");
        carte10 = new Carte("10", "Cœur");
    }

    @Test
    public void testAjouterDessus() {
        paquet.ajouterDessus(carteAs);
        assertEquals(1, paquet.taille());
        assertEquals(carteAs, paquet.getCarte(0));
    }

    @Test
    public void testAjouterDessous() {
        paquet.ajouterDessous(carteRoi);
        assertEquals(1, paquet.taille());
        assertEquals(carteRoi, paquet.getCarte(0));
    }

    @Test
    public void testRetirerPremiere() {
        paquet.ajouterDessus(carteAs);
        paquet.ajouterDessus(carteRoi);

        Carte retirer = paquet.retirerPremiere();

        assertEquals(carteRoi, retirer); // la dernière ajoutée sort d’abord
        assertEquals(1, paquet.taille());
    }

    @Test
    public void testMelanger() {
        paquet.ajouterDessus(carteAs);
        paquet.ajouterDessus(carteRoi);

        paquet.melanger();

        assertEquals(2, paquet.taille()); // ordre peut changer, pas le nombre
    }

    @Test
    public void testCalculerScore() {
        paquet.ajouterDessus(carteAs);
        paquet.ajouterDessus(carte10);
        paquet.ajouterDessus(carteRoi);

        assertEquals(21, paquet.calculerScore()); // 11 + 10 + 10 = 21 (As ajusté)
    }

    @Test
    public void testContientAsCompte11() {
        paquet.ajouterDessus(carteAs);
        paquet.ajouterDessus(carte10);

        assertTrue(paquet.contientAsCompte11());
    }

    @Test
    public void testEstVide() {
        assertTrue(paquet.estVide());
        paquet.ajouterDessus(carteAs);
        assertFalse(paquet.estVide());
    }
}
