package blackjack;

import org.junit.*;
import static org.junit.Assert.*; 

import cartes.*;
import blackjack.*;

public class TestStrategie {

    private StrategieIA strat;
    private Blackjack jeu;
    private JoueurIA ia;
    private JoueurCroupier croupier;

    @Before
    public void testConstructeur() {
        strat = new StrategieAdaptive();
        jeu = new Blackjack();

        ia = new JoueurIA("IA", new Paquet(), 100.0, strat);
        croupier = new JoueurCroupier("Croupier", new Paquet(), 0, false);
        jeu.setCroupier(croupier);
    }

    private void verifierAction(String[] mainIA, String carteCroupier, Actions expected) {
        ia.getMain().vider();
        for (String val : mainIA) {
            ia.recevoirCarte(new Carte(val, "Coeur"));
        }

        croupier.getMain().vider();
        croupier.recevoirCarte(new Carte(carteCroupier, "Pique"));

        Actions action = strat.deciderAction(ia, jeu);
        assertEquals(expected, action);
    }

    @Test
    public void testSoftHands() {
        verifierAction(new String[]{"As", "7"}, "10", Actions.TIRER);
        verifierAction(new String[]{"As", "7"}, "5", Actions.DOUBLER);
        verifierAction(new String[]{"As", "6"}, "4", Actions.DOUBLER);
        verifierAction(new String[]{"As", "3"}, "6", Actions.DOUBLER);
    }

    @Test
    public void testHardHands() {
        verifierAction(new String[]{"10", "10"}, "6", Actions.RESTER);
        verifierAction(new String[]{"5", "6"}, "9", Actions.DOUBLER);
        verifierAction(new String[]{"10", "2"}, "2", Actions.TIRER);
        verifierAction(new String[]{"10", "2"}, "5", Actions.RESTER);
    }
}
