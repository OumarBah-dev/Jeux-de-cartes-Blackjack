package view;

import javax.swing.*;
import java.awt.*;
import controller.BlackjackController;

/**
 * Fenêtre principale du jeu de Blackjack
 */
public class VueBlackjackGUI extends JFrame {
    private PanelMise panelMise;
    private PanelPlateau panelPlateau;
    private PanelBoutons panelBoutons;
    private BlackjackController controller;

    public VueBlackjackGUI() {
        initialiserFenetre();
        controller = new BlackjackController(this);
        construireInterface();
    }

    private void initialiserFenetre() {
        setTitle("♠♥♦♣ Blackjack ♣♦♥♠");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void construireInterface() {
        // Panel principal avec dégradé
        GradientPanel panelPrincipal = new GradientPanel(
            new Color(0, 60, 0), 
            new Color(0, 100, 0)
        );
        
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Créer les panels
        panelMise = new PanelMise();
        panelPlateau = new PanelPlateau();
        panelBoutons = new PanelBoutons(controller);

        // Ajouter les panels
        panelPrincipal.add(panelMise, BorderLayout.NORTH);
        panelPrincipal.add(panelPlateau, BorderLayout.CENTER);
        panelPrincipal.add(panelBoutons, BorderLayout.EAST);

        add(panelPrincipal);
    }

    // Getters
    public PanelMise getPanelMise() {
        return panelMise;
    }

    public PanelPlateau getPanelPlateau() {
        return panelPlateau;
    }

    public PanelBoutons getPanelBoutons() {
        return panelBoutons;
    }

    public BlackjackController getController() {
        return controller;
    }
}