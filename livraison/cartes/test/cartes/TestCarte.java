package cartes;

import org.junit.*;
import static org.junit.Assert.*;

public class TestCarte {

    @Test
    public void testCarte() {
        Carte roi = new Carte("Roi", "Coeur");
        assertEquals("Roi", roi.getHauteur());
        assertEquals("Coeur", roi.getCouleur());
        assertEquals(10, roi.getPoints());
    }

    @Test
    public void testCarteAs() {
        Carte as = new Carte("As", "Pique");
        assertEquals("As", as.getHauteur());
        assertEquals("Pique", as.getCouleur());
        assertEquals(11, as.getPoints());
    }

    @Test
    public void testCarteNumerique() {
        Carte sept = new Carte("7", "Carreau");
        assertEquals("7", sept.getHauteur());
        assertEquals("Carreau", sept.getCouleur());
        assertEquals(7, sept.getPoints());
    }

    @Test
    public void testCarteInvalide() {
        Carte fake = new Carte("Dragon", "Or");
        assertEquals(0, fake.getPoints());
    }

}
