package blackjack;

import static org.junit.Assert.*;
import org.junit.*;

import blackjack.*;

public class TestBanque {
    
    Banque banque = new Banque(100.0);
    
    @Test
    public void testConstructeur() {
        assertEquals(100.0, banque.getSolde(), 0.001);
    }

    @Test
    public void testAjouter() {
        banque.ajouter(50.0);
        assertEquals( 150.0, banque.getSolde(), 0.001);
    }

    @Test
    public void testRetirer() {
        banque.retirer(30.0);
        assertEquals(70.0, banque.getSolde(), 0.001);
    }

    @Test
    public void testAjouterEtRetirer() {
        banque.ajouter(20.0);
        banque.retirer(10.0);
        assertEquals(110.0, banque.getSolde(), 0.001);
    }

    @Test
    public void testDR() {
        banque.retirer(200.0);
        assertEquals(-100.0, banque.getSolde(), 0.001);
        banque.ajouter(-50.0);
        assertEquals(-100.0, banque.getSolde(), 0.001);
    }


    @Test
    public void testOperationsSuccessives() {
        banque.ajouter(50.0);
        banque.retirer(20.0);
        banque.ajouter(10.0);
        banque.retirer(5.0);
        assertEquals( 135.0, banque.getSolde(), 0.001);
    }

}
