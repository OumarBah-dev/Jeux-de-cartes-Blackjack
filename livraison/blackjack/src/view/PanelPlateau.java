package view;

import javax.swing.*;
import java.awt.*;
import blackjack.*;
import cartes.*;

public class PanelPlateau extends JPanel {
    private final JPanel zoneCroupier = zone(" CROUPIER ");
    private final JPanel zoneJoueurs = new JPanel();
    private boolean mancheTerminee = false;

    public PanelPlateau() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(0, 80, 0));
        
        zoneJoueurs.setBackground(new Color(0, 100, 0));
        zoneJoueurs.setLayout(new GridLayout(0, 1, 10, 10));
        
        add(zoneCroupier, BorderLayout.NORTH);
        add(new JScrollPane(zoneJoueurs), BorderLayout.CENTER);
    }

    private JPanel zone(String titre) {
        JPanel p = new JPanel();
        p.setBackground(new Color(0, 120, 0));
        p.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255, 215, 0), 2),
            titre, 0, 0, 
            new Font("Arial", Font.BOLD, 16), 
            new Color(255, 215, 0)));
        p.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        return p;
    }

    private JPanel renduMain(AbstractJoueur j) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);

        // Déterminer si c'est un joueur IA ou humain
        boolean estIA = (j instanceof JoueurIA);
        String icone = estIA ? "🤖" : "👤";
        Color couleurScore = estIA ? new Color(255, 200, 150) : new Color(150, 255, 150);

        // Info joueur avec icône
        JLabel head = new JLabel(icone + " " + j.getNom() + " — Score: " + j.calculerScore());
        head.setForeground(couleurScore);
        head.setFont(new Font("Arial", Font.BOLD, 14));
        head.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Colorer le score selon la valeur
        int score = j.calculerScore();
        if (score > 21) {
            head.setForeground(new Color(255, 100, 100)); // Rouge pour BUST
        } else if (score == 21) {
            head.setForeground(new Color(100, 255, 100)); // Vert pour 21
        }
        
        p.add(head);
        p.add(Box.createVerticalStrut(5));

        // Cartes
        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        cartesPanel.setOpaque(false);
        for (int i = 0; i < j.getMain().taille(); i++) {
            Carte c = j.getMain().getCarte(i);
            cartesPanel.add(new CarteGraphique(c));
        }
        p.add(cartesPanel);

        return p;
    }

    public void afficherEtatJeu(Blackjack jeu) {
        zoneCroupier.removeAll();
        zoneJoueurs.removeAll();

        // === CROUPIER ===
        JPanel pC = new JPanel();
        pC.setLayout(new BoxLayout(pC, BoxLayout.Y_AXIS));
        pC.setOpaque(false);

        JLabel scoreCroupierLabel = new JLabel();
        scoreCroupierLabel.setForeground(new Color(255, 215, 0));
        scoreCroupierLabel.setFont(new Font("Arial", Font.BOLD, 14));
        scoreCroupierLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel cartesCroupier = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        cartesCroupier.setOpaque(false);

        if (jeu.getCroupier().getMain().taille() > 0) {
            for (int i = 0; i < jeu.getCroupier().getMain().taille(); i++) {
                Carte c = jeu.getCroupier().getMain().getCarte(i);
                if (i == 1 && !mancheTerminee) {
                    // Carte cachée
                    cartesCroupier.add(new CarteGraphique(null));
                    scoreCroupierLabel.setText("Score visible: " + jeu.getCarteVisibleCroupier() + " 🔒");
                } else {
                    cartesCroupier.add(new CarteGraphique(c));
                }
            }
            
            if (mancheTerminee) {
                int scoreFinal = jeu.getCroupier().calculerScore();
                scoreCroupierLabel.setText("Score: " + scoreFinal);
                if (scoreFinal > 21) {
                    scoreCroupierLabel.setForeground(new Color(255, 100, 100));
                }
            }
        }

        pC.add(scoreCroupierLabel);
        pC.add(Box.createVerticalStrut(5));
        pC.add(cartesCroupier);
        zoneCroupier.add(pC);

        // === JOUEURS ===
        for (AbstractJoueur j : jeu.getJoueurs()) {
            // Déterminer si c'est IA ou humain pour la couleur du cadre
            boolean estIA = (j instanceof JoueurIA);
            String icone = estIA ? "🤖" : "👤";
            String typeJoueur = estIA ? " (IA - Joue automatiquement)" : " (Humain - Vous contrôlez)";
            Color couleurBordure = estIA ? new Color(180, 140, 100) : new Color(100, 180, 100);
            Color couleurFond = estIA ? new Color(0, 100, 80) : new Color(0, 120, 0);
            
            JPanel bloc = new JPanel();
            bloc.setBackground(couleurFond);
            bloc.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(couleurBordure, 2),
                icone + " " + j.getNom() + typeJoueur, 
                0, 0, 
                new Font("Arial", Font.BOLD, 13), 
                couleurBordure.brighter()));
            
            bloc.setLayout(new BorderLayout(5, 5));
            bloc.add(renduMain(j), BorderLayout.CENTER);

            JLabel solde = new JLabel(String.format(
                "💰 Mise: %.2f € — Solde: %.2f €", 
                j.getMise(), 
                j.getSolde()
            ));
            solde.setForeground(new Color(255, 220, 120));
            solde.setFont(new Font("Arial", Font.PLAIN, 12));
            solde.setHorizontalAlignment(SwingConstants.CENTER);
            bloc.add(solde, BorderLayout.SOUTH);

            zoneJoueurs.add(bloc);
        }

        revalidate();
        repaint();
    }

    public void setMancheTerminee(boolean terminee) {
        this.mancheTerminee = terminee;
    }

    /**
     * Révèle la carte du croupier avec un petit délai pour le suspense.
     */
    public void revelerCarteCroupierAvecDelai(Blackjack jeu) {
        // Affiche d'abord l'état sans la carte révélée
        setMancheTerminee(false);
        afficherEtatJeu(jeu);

        // Timer pour révéler après 750ms
        Timer timer = new Timer(750, e -> {
            setMancheTerminee(true);
            afficherEtatJeu(jeu);
        });
        timer.setRepeats(false);
        timer.start();
    }
}