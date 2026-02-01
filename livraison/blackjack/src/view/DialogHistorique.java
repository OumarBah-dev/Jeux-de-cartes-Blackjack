package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import blackjack.Partie;
import blackjack.AbstractJoueur;
import java.util.List;

public class DialogHistorique extends JDialog {
    public DialogHistorique(JFrame parent, List<Partie> historique) {
        super(parent, " Historique des parties", true);
        setSize(900, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // Titre
        JLabel titre = new JLabel("📊 Historique complet de toutes les parties jouées");
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        titre.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setForeground(new Color(0, 100, 150));
        add(titre, BorderLayout.NORTH);

        if (historique == null || historique.isEmpty()) {
            // Aucune partie
            JPanel panelVide = new JPanel(new BorderLayout());
            panelVide.setBackground(Color.WHITE);
            
            JLabel lblVide = new JLabel("<html><center>📭<br><br>Aucune partie jouée pour le moment.<br><br>Lancez une manche pour commencer à jouer !</center></html>");
            lblVide.setFont(new Font("Arial", Font.PLAIN, 16));
            lblVide.setHorizontalAlignment(SwingConstants.CENTER);
            lblVide.setForeground(Color.GRAY);
            panelVide.add(lblVide, BorderLayout.CENTER);
            
            add(panelVide, BorderLayout.CENTER);
        } else {
            // Créer le tableau
            JTable table = creerTableauHistorique(historique);
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            add(scrollPane, BorderLayout.CENTER);

            // Panel de statistiques en bas
            JPanel panelStats = creerPanelStatistiques(historique);
            add(panelStats, BorderLayout.SOUTH);
        }

        // Bouton fermer
        JPanel panelBouton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBouton.setBackground(Color.WHITE);
        
        JButton btnFermer = new JButton("✓ Fermer");
        btnFermer.setPreferredSize(new Dimension(140, 40));
        btnFermer.setBackground(new Color(150, 200, 255));
        btnFermer.setForeground(Color.BLACK);
        btnFermer.setFocusPainted(false);
        btnFermer.setFont(new Font("Arial", Font.BOLD, 13));
        btnFermer.setOpaque(true);
        
        // Effet de survol
        addHoverEffect(btnFermer);
        
        btnFermer.addActionListener(e -> dispose());
        panelBouton.add(btnFermer);
        
        add(panelBouton, BorderLayout.PAGE_END);
    }

    /**
     * Crée le tableau JTable avec l'historique
     */
    private JTable creerTableauHistorique(List<Partie> historique) {
        // Colonnes du tableau
        String[] colonnes = {
            "Partie N° ", "Joueurs", "Type", "Mise (€)", "Score", "Résultat", "Solde final (€)", "Banque (€)"
        };

        // Compter le nombre total de lignes
        int nbLignes = 0;
        for (Partie p : historique) {
            nbLignes += p.getNombreJoueurs() + 1; // +1 pour le croupier
        }

        // Créer les données
        Object[][] donnees = new Object[nbLignes][8];
        int ligne = 0;

        for (Partie partie : historique) {
            int numeroPartie = partie.getNumero();
            
            // Parcourir les informations des joueurs
            for (int i = 0; i < partie.getNombreJoueurs(); i++) {
                String nomJoueur = partie.getNomJoueur(i);
                double mise = partie.getMiseJoueur(i);
                int score = partie.getScoreJoueur(i);
                boolean aGagne = partie.aGagneJoueur(i);
                double soldeFinal = partie.getSoldeJoueur(i);
                
                // Déterminer le type
                String type = nomJoueur.contains("IA") ? "🤖 IA" : "👤 Humain";
                
                // Déterminer le résultat
                String resultat;
                if (score > 21) {
                    resultat = "💥 BUST";
                } else if (aGagne) {
                    resultat = "✅ Gagné";
                } else {
                    resultat = "❌ Perdu";
                }
                
                donnees[ligne][0] = numeroPartie;
                donnees[ligne][1] = nomJoueur;
                donnees[ligne][2] = type;
                donnees[ligne][3] = String.format("%.2f", mise);
                donnees[ligne][4] = score;
                donnees[ligne][5] = resultat;
                donnees[ligne][6] = String.format("%.2f", soldeFinal);
                donnees[ligne][7] = (i == 0) ? String.format("%.2f", partie.getSoldeBanque()) : "";
                
                ligne++;
            }
            
            // Ajouter le croupier
            int scoreCroupier = partie.getScoreCroupier();
            donnees[ligne][0] = numeroPartie;
            donnees[ligne][1] = "Croupier";
            donnees[ligne][2] = "🎩 Dealer";
            donnees[ligne][3] = "-";
            donnees[ligne][4] = scoreCroupier + (scoreCroupier > 21 ? " 💥" : "");
            donnees[ligne][5] = scoreCroupier > 21 ? "💥 BUST" : "✓ OK";
            donnees[ligne][6] = "-";
            donnees[ligne][7] = "";
            
            ligne++;
        }

        // Créer le modèle de tableau (non éditable)
        DefaultTableModel model = new DefaultTableModel(donnees, colonnes) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        
        // Configuration du tableau
        table.setFont(new Font("Monospaced", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(new Color(200, 230, 255));
        table.setSelectionForeground(Color.BLACK);

        // En-têtes
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(100, 150, 200));
        // header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        // Largeur des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(40);  // N°
        table.getColumnModel().getColumn(1).setPreferredWidth(120); // Joueur
        table.getColumnModel().getColumn(2).setPreferredWidth(80);  // Type
        table.getColumnModel().getColumn(3).setPreferredWidth(80);  // Mise
        table.getColumnModel().getColumn(4).setPreferredWidth(60);  // Score
        table.getColumnModel().getColumn(5).setPreferredWidth(100); // Résultat
        table.getColumnModel().getColumn(6).setPreferredWidth(100); // Solde
        table.getColumnModel().getColumn(7).setPreferredWidth(100); // Banque

        // Centrer certaines colonnes
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        // Renderer personnalisé pour les résultats
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(CENTER);
                
                if (!isSelected) {
                    String val = value.toString();
                    if (val.contains("Gagné")) {
                        c.setBackground(new Color(200, 255, 200));
                    } else if (val.contains("BUST")) {
                        c.setBackground(new Color(255, 200, 200));
                    } else if (val.contains("Perdu")) {
                        c.setBackground(new Color(255, 240, 200));
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }
                return c;
            }
        });

        return table;
    }

    /**
     * Crée le panel de statistiques
    */
    private JPanel creerPanelStatistiques(List<Partie> historique) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        panel.setBackground(new Color(240, 245, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 150, 200), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblNbParties = new JLabel("🎲 Parties jouées : " + historique.size());
        lblNbParties.setFont(new Font("Arial", Font.BOLD, 14));
        lblNbParties.setForeground(new Color(0, 80, 150));

        panel.add(lblNbParties);

        return panel;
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