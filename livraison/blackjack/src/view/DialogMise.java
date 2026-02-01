package view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import blackjack.AbstractJoueur;
import blackjack.JoueurHumain;

/**
 * Dialogue pour que les joueurs placent leurs mises avant une manche.
 */
public class DialogMise extends JDialog 
{
    private final List<LigneMise> lignesMise = new ArrayList<>();
    private boolean misesValidees = false;

    public static class LigneMise {
        public AbstractJoueur joueur;
        JSpinner spinnerMise;

        LigneMise(AbstractJoueur joueur) {
            this.joueur = joueur;
            
            // Le Spinner va de 0 au solde du joueur, avec un pas de 5
            // La valeur par défaut est la mise précédente, ou 10 si c'était 0
            double misePrecedente = joueur.getMise() > 0 ? joueur.getMise() : 10.0;
            double miseInitiale = Math.min(misePrecedente, joueur.getSolde());
            
            this.spinnerMise = new JSpinner(new SpinnerNumberModel(
                miseInitiale,           // valeur initiale
                0.0,                    // minimum
                joueur.getSolde(),      // maximum
                5.0                     // pas
            ));
            
            // Formater l'affichage
            JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spinnerMise, "0.00");
            spinnerMise.setEditor(editor);
        }

        JPanel getPanel() {
            JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            p.setBackground(new Color(240, 240, 240));
            p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            
            JLabel lblJoueur = new JLabel(joueur.getNom());
            lblJoueur.setFont(new Font("Arial", Font.BOLD, 14));
            lblJoueur.setPreferredSize(new Dimension(120, 25));
            
            JLabel lblSolde = new JLabel(String.format("Solde: %.2f €", joueur.getSolde()));
            lblSolde.setForeground(new Color(0, 100, 0));
            lblSolde.setPreferredSize(new Dimension(120, 25));
            
            JLabel lblMise = new JLabel("Mise:");
            spinnerMise.setPreferredSize(new Dimension(100, 25));
            
            p.add(lblJoueur);
            p.add(lblSolde);
            p.add(lblMise);
            p.add(spinnerMise);
            
            return p;
        }

        public double getMise() {
            return ((Number) spinnerMise.getValue()).doubleValue();
        }
    }

    public DialogMise(JFrame parent, List<AbstractJoueur> joueurs) {
        super(parent, "Placer vos mises", true);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // Titre
        JLabel titre = new JLabel("Choisissez vos mises pour cette manche");
        titre.setFont(new Font("Arial", Font.BOLD, 16));
        titre.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        add(titre, BorderLayout.NORTH);

        // Panel des mises
        JPanel panelMises = new JPanel();
        panelMises.setLayout(new BoxLayout(panelMises, BoxLayout.Y_AXIS));
        panelMises.setBackground(Color.WHITE);
        panelMises.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        boolean auMoinsUnJoueurPeutJouer = false;

        for (AbstractJoueur joueur : joueurs) {
            // On ne demande la mise que pour les joueurs humains
            if (joueur instanceof JoueurHumain) {
                if (joueur.getSolde() > 0) {
                    LigneMise ligne = new LigneMise(joueur);
                    lignesMise.add(ligne);
                    panelMises.add(ligne.getPanel());
                    panelMises.add(Box.createVerticalStrut(10));
                    auMoinsUnJoueurPeutJouer = true;
                } else {
                    JPanel panelElimine = new JPanel(new FlowLayout(FlowLayout.LEFT));
                    panelElimine.setBackground(new Color(250, 220, 220));
                    panelElimine.setBorder(BorderFactory.createLineBorder(Color.RED));
                    
                    JLabel lblElimine = new JLabel("⚠ " + joueur.getNom() + " - Solde épuisé");
                    lblElimine.setForeground(Color.RED);
                    lblElimine.setFont(new Font("Arial", Font.ITALIC, 12));
                    panelElimine.add(lblElimine);
                    
                    panelMises.add(panelElimine);
                    panelMises.add(Box.createVerticalStrut(10));
                }
            }
        }

        if (!auMoinsUnJoueurPeutJouer) {
            JLabel lblAucun = new JLabel("⚠ Aucun joueur humain ne peut miser !");
            lblAucun.setForeground(Color.RED);
            lblAucun.setHorizontalAlignment(SwingConstants.CENTER);
            panelMises.add(lblAucun);
        }

        JScrollPane scrollPane = new JScrollPane(panelMises);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // Boutons
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBoutons.setBackground(Color.WHITE);

        JButton btnAnnuler = new JButton("Annuler");
        btnAnnuler.setPreferredSize(new Dimension(120, 35));
        btnAnnuler.setBackground(new Color(255, 150, 150));
        btnAnnuler.setForeground(Color.BLACK); // TEXTE NOIR
        btnAnnuler.setOpaque(true);
        btnAnnuler.addActionListener(e -> dispose());

        JButton btnValider = new JButton("✓ Lancer la manche");
        btnValider.setPreferredSize(new Dimension(160, 35));
        btnValider.setBackground(new Color(120, 220, 130));
        btnValider.setForeground(Color.BLACK); // TEXTE NOIR
        btnValider.setFocusPainted(false);
        btnValider.setFont(new Font("Arial", Font.BOLD, 12));
        btnValider.setOpaque(true);
        btnValider.setEnabled(auMoinsUnJoueurPeutJouer);
        
        btnValider.addActionListener(e -> {
            misesValidees = true;
            dispose();
        });

        panelBoutons.add(btnAnnuler);
        panelBoutons.add(btnValider);
        add(panelBoutons, BorderLayout.SOUTH);

        // Ajouter effets de survol
        addHoverEffect(btnAnnuler);
        addHoverEffect(btnValider);

        pack();
        setMinimumSize(new Dimension(500, 200));
        setLocationRelativeTo(parent);
    }

    public boolean isMisesValidees() {
        return misesValidees;
    }

    public List<LigneMise> getLignesMise() {
        return lignesMise;
    }

    /**
     * Ajoute un effet de survol à un bouton
     */
    private void addHoverEffect(JButton button) {
        Color originalBg = button.getBackground();
        Color hoverBg = brightness(originalBg, 1.15f);
        Color pressBg = brightness(originalBg, 0.85f);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalBg);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(pressBg);
                }
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                }
            }
        });
    }

    private Color brightness(Color color, float factor) {
        int r = Math.min(255, (int)(color.getRed() * factor));
        int g = Math.min(255, (int)(color.getGreen() * factor));
        int b = Math.min(255, (int)(color.getBlue() * factor));
        return new Color(r, g, b);
    }
}