package blackjack;

import org.junit.*;
import static org.junit.Assert.*;

import java.util.*;

import cartes.*;

public class TestPartie {

    private Partie partie;
    private JoueurCroupier croupier;
    private Banque banque;
    private List<AbstractJoueur> joueurs;

    @Before
    public void setUp() {
        banque = new Banque(1000);
        croupier = new JoueurCroupier("Croupier", new Paquet(), 100, false);

        joueurs = new ArrayList<>();
        joueurs.add(new JoueurHumain("John", new Paquet(), 100, false));
        joueurs.add(new JoueurIA("Doe", new Paquet(), 100, new StrategieAdaptive()));

        partie = new Partie(1, joueurs, croupier, banque);
    }

    @Test
    public void testAjouterInfosEtSolde() {
        partie.ajouterInfoJoueur("John", 50, 20, 120, true);
        partie.ajouterInfoJoueur("Doe", 30, 18, 70, false);
        partie.setSoldeBanque(950);

        String resume = partie.getResume();

        assertTrue(resume.contains("Partie n°1"));
        assertTrue(resume.contains("John"));
        assertTrue(resume.contains("Doe"));
        assertTrue(resume.contains("Banque: 950"));
    }

    @Test
    public void testGetNumero() {
        assertEquals(1, partie.getNumero());
    }
}
