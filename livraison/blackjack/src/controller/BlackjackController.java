package controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import blackjack.*;
import cartes.*;
import view.VueBlackjackGUI;
import view.StartDialog;
import view.DialogMise;
import view.DialogHistorique;
import view.DialogConfirmation;

/**
 * Contrôleur principal du jeu de Blackjack.
 * Gère toutes les interactions entre la vue et le modèle.
*/
public class BlackjackController {
    private VueBlackjackGUI vue;
    private Blackjack modele;
    private boolean mancheEnCours = false;
    private int joueurActifIndex = 0;
    private int typePaquetChoisi = 52; 

    public BlackjackController(VueBlackjackGUI vue) 
    {
        this.vue = vue;
    }

    /**
     * Applique la configuration choisie dans le dialogue de démarrage
     */
    public void appliquerConfiguration(int typeDeck, int nbJoueurs, List<StartDialog.LigneJoueur> lignesJoueurs) {
        // Mémoriser le type de paquet choisi
        this.typePaquetChoisi = typeDeck;
        
        // Créer le paquet selon le type choisi
        Paquet paquet = (typeDeck == 52) ? FactoryPaquet.creerJeu52() : FactoryPaquet.creerJeu32();
        
        // Initialiser le modèle
        modele = new Blackjack(paquet);
        
        // Créer les joueurs
        List<String> nomsJoueurs = new ArrayList<>();
        int nbHumains = 0;
        int nbIA = 0;
        
        for (StartDialog.LigneJoueur ligne : lignesJoueurs) {
            AbstractJoueur joueur;
            if (ligne.isIA) {
                joueur = new JoueurIA(ligne.nom, new Paquet(), ligne.solde, new StrategieAdaptive());
                nbIA++;
            } else {
                joueur = new JoueurHumain(ligne.nom, new Paquet(), ligne.solde, false);
                nbHumains++;
            }
            joueur.miser(ligne.mise);
            modele.getJoueurs().add(joueur);
            nomsJoueurs.add(ligne.nom + (ligne.isIA ? " (IA)" : " (Humain)"));
        }
        
        // Mettre à jour l'interface
        vue.getPanelMise().afficherInfosInit(nomsJoueurs);
        vue.getPanelMise().setBanque(modele.getBanque().getSolde());
        vue.getPanelMise().setMessage("Configuration terminée ! Cliquez sur LANCER pour commencer.");
        
        JOptionPane.showMessageDialog(vue, 
            "Configuration réussie !\n\n" +
            "Joueurs humains : " + nbHumains + " (vous contrôlez leur jeu)\n" +
            "Joueurs IA : " + nbIA + " (jouent automatiquement)\n" +
            "Croupier : ajouté automatiquement\n\n" +
            "Cliquez sur LANCER pour démarrer la première manche !",
            "Prêt à jouer", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Lance une nouvelle manche
     */
    public void lancerManche() {
        if (modele == null) {
            // Afficher le dialogue de configuration
            StartDialog dialog = new StartDialog(vue, this);
            dialog.setVisible(true);
            return;
        }

        // Vérifier que les joueurs ont assez d'argent
        boolean peutJouer = false;
        for (AbstractJoueur joueur : modele.getJoueurs()) {
            if (joueur.getSolde() > 0) {
                peutJouer = true;
                break;
            }
        }

        if (!peutJouer) {
            JOptionPane.showMessageDialog(vue, 
                " Tous les joueurs sont à court d'argent !\nLa partie est terminée.",
                "Fin de partie", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Demander les mises aux joueurs humains
        DialogMise dialogMise = new DialogMise(vue, modele.getJoueurs());
        dialogMise.setVisible(true);

        if (!dialogMise.isMisesValidees()) {
            return; // L'utilisateur a annulé
        }

        // Appliquer les mises
        for (DialogMise.LigneMise ligne : dialogMise.getLignesMise()) {
            ligne.joueur.miser(ligne.getMise());
        }

        // Mises automatiques pour les IA
        for (AbstractJoueur joueur : modele.getJoueurs()) {
            if (joueur instanceof JoueurIA && joueur.getMise() == 0) {
                double miseIA = Math.min(10, joueur.getSolde());
                joueur.miser(miseIA);
            }
        }

        // Vider les mains
        for (AbstractJoueur joueur : modele.getJoueurs()) {
            joueur.getMain().vider();
        }
        modele.getCroupier().getMain().vider();

        // Distribuer les cartes
        modele.distribuerCartes();

        // Mettre à jour l'interface
        mancheEnCours = true;
        joueurActifIndex = 0;
        vue.getPanelPlateau().setMancheTerminee(false);
        vue.getPanelPlateau().afficherEtatJeu(modele);
        vue.getPanelMise().setBanque(modele.getBanque().getSolde());

        // Démarrer le tour du premier joueur
        demarrerTourJoueur();
    }

    /**
     * Démarre le tour du joueur actif
     */
    private void demarrerTourJoueur() {
        if (joueurActifIndex >= modele.getJoueurs().size()) {
            // Tous les joueurs ont joué
            jouerTourCroupier();
            return;
        }

        AbstractJoueur joueur = modele.getJoueurs().get(joueurActifIndex);
        
        // Vérifier si le joueur a déjà 21 ou plus
        if (joueur.calculerScore() >= 21) {
            passerAuJoueurSuivant();
            return;
        }

        if (joueur instanceof JoueurIA) {
            // Joueur IA : joue automatiquement
            vue.getPanelBoutons().setEnabledActions(false);
            vue.getPanelMise().setMessage(" Tour de " + joueur.getNom() + " (IA joue automatiquement...)");
            
            // Timer pour simuler la réflexion de l'IA
            Timer timer = new Timer(1500, e -> {
                joueur.jouer(modele);
                vue.getPanelPlateau().afficherEtatJeu(modele);
                
                // Afficher l'action de l'IA
                int score = joueur.calculerScore();
                if (score > 21) {
                    JOptionPane.showMessageDialog(vue,
                        " " + joueur.getNom() + " a dépassé 21 !\nScore final : " + score,
                        "IA - BUST",
                        JOptionPane.INFORMATION_MESSAGE);
                }
                
                passerAuJoueurSuivant();
            });
            timer.setRepeats(false);
            timer.start();
            
        } else {
            // Joueur humain : activer les boutons
            vue.getPanelBoutons().setEnabledActions(true);
            vue.getPanelMise().setMessage("À vous de jouer : " + joueur.getNom() + " - Choisissez une action");
        }
    }

    /**
     * Tirer une carte
    */
    public void tirer() {
        if (!mancheEnCours || joueurActifIndex >= modele.getJoueurs().size()) {
            return;
        }

        AbstractJoueur joueur = modele.getJoueurs().get(joueurActifIndex);
        
        if (!(joueur instanceof JoueurHumain)) {
            JOptionPane.showMessageDialog(vue, 
                " Ce n'est pas votre tour !\nC'est au tour de : " + joueur.getNom(),
                "Erreur",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Vérifier si le paquet est vide
        if (modele.getPaquetPrincipal().estVide()) {
            JOptionPane.showMessageDialog(vue,
                " Le paquet est vide !\n\n" +
                "Le paquet va être recréé et mélangé.",
                "Paquet vide",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Recréer le paquet
            recreerPaquet();
        }

        Carte carte = modele.getPaquetPrincipal().tirerRandom();
        if (carte != null) {
            joueur.recevoirCarte(carte);
            vue.getPanelPlateau().afficherEtatJeu(modele);
            
            int score = joueur.calculerScore();
            if (score > 21) {
                JOptionPane.showMessageDialog(vue, 
                    "💥 BUST ! Vous avez dépassé 21 !\n\n" +
                    joueur.getNom() + " - Score final : " + score,
                    "Dommage...", 
                    JOptionPane.WARNING_MESSAGE);
                passerAuJoueurSuivant();
            } else if (score == 21) {
                JOptionPane.showMessageDialog(vue, 
                    "🎉 21 ! Score parfait !\n\n" +
                    joueur.getNom() + " reste automatiquement.",
                    "Blackjack !", 
                    JOptionPane.INFORMATION_MESSAGE);
                passerAuJoueurSuivant();
            }
        } else {
            // Si toujours null après recréation
            JOptionPane.showMessageDialog(vue,
                "❌ Erreur : Impossible de tirer une carte.\n\n" +
                "La partie doit être arrêtée.",
                "Erreur critique",
                JOptionPane.ERROR_MESSAGE);
            mancheEnCours = false;
            vue.getPanelBoutons().setEnabledActions(false);
        }
    }

    /**
     * Rester
     */
    public void rester() {
        if (!mancheEnCours || joueurActifIndex >= modele.getJoueurs().size()) {
            return;
        }

        AbstractJoueur joueur = modele.getJoueurs().get(joueurActifIndex);
        
        if (!(joueur instanceof JoueurHumain)) {
            JOptionPane.showMessageDialog(vue, 
                "Ce n'est pas votre tour !",
                "Erreur",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        passerAuJoueurSuivant();
    }

    /**
     * Doubler la mise
     */
    public void doubler() {
        if (!mancheEnCours || joueurActifIndex >= modele.getJoueurs().size()) {
            return;
        }

        AbstractJoueur joueur = modele.getJoueurs().get(joueurActifIndex);
        
        if (!(joueur instanceof JoueurHumain)) {
            JOptionPane.showMessageDialog(vue, 
                " Ce n'est pas votre tour !",
                "Erreur",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (joueur.getSolde() < joueur.getMise()) {
            JOptionPane.showMessageDialog(vue, 
                "Solde insuffisant pour doubler !\n\n" +
                "Solde actuel : " + String.format("%.2f", joueur.getSolde()) + "€\n" +
                "Mise à doubler : " + String.format("%.2f", joueur.getMise()) + "€",
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Vérifier si le paquet est vide
        if (modele.getPaquetPrincipal().estVide()) {
            JOptionPane.showMessageDialog(vue,
                "🃏 Le paquet est vide !\n\n" +
                "Le paquet va être recréé et mélangé.",
                "Paquet vide",
                JOptionPane.INFORMATION_MESSAGE);
            recreerPaquet();
        }

        // Doubler la mise
        double miseInitiale = joueur.getMise();
        joueur.miser(miseInitiale);
        
        // Tirer une seule carte
        Carte carte = modele.getPaquetPrincipal().tirerRandom();
        if (carte != null) {
            joueur.recevoirCarte(carte);
            vue.getPanelPlateau().afficherEtatJeu(modele);
            
            JOptionPane.showMessageDialog(vue,
                "Mise doublée à " + String.format("%.2f", joueur.getMise()) + "€\n" +
                "Carte tirée : " + carte + "\n" +
                "Score final : " + joueur.calculerScore(),
                "Doubler",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(vue,
                "Erreur : Impossible de tirer une carte.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }

        passerAuJoueurSuivant();
    }

    /**
     * Abandonner la manche
     */
    public void abandonner() {
        if (!mancheEnCours) {
            return;
        }

        DialogConfirmation dialog = new DialogConfirmation(vue);
        if (dialog.confirmer()) {
            // Tous les joueurs perdent leur mise
            for (AbstractJoueur joueur : modele.getJoueurs()) {
                modele.getBanque().ajouter(joueur.getMise());
                joueur.perdre();
            }
            
            terminerManche();
            JOptionPane.showMessageDialog(vue, 
                "Manche abandonnée\n\nToutes les mises sont perdues.",
                "Abandon", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Afficher l'historique
     */
    public void afficherHistorique() {
        if (modele == null) {
            JOptionPane.showMessageDialog(vue, 
                "ℹAucune partie en cours.\n\nConfigurez d'abord une partie avec LANCER.",
                "Historique", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        DialogHistorique dialog = new DialogHistorique(vue, modele.getHistorique());
        dialog.setVisible(true);
    }

    /**
     * Quitter le jeu
     */
    public void quitter() {
        int choix = JOptionPane.showConfirmDialog(vue,
            "Voulez-vous vraiment quitter le jeu ?\n\nToute progression non sauvegardée sera perdue.",
            "Quitter",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (choix == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Passer au joueur suivant
     */
    private void passerAuJoueurSuivant() {
        joueurActifIndex++;
        demarrerTourJoueur();
    }

    /**
     * Jouer le tour du croupier
     */
    private void jouerTourCroupier() {
        vue.getPanelBoutons().setEnabledActions(false);
        vue.getPanelMise().setMessage("🎩 Tour du croupier...");
        
        // Timer pour le suspense
        Timer timer = new Timer(1500, e -> {
            // Vérifier le paquet avant que le croupier joue
            if (modele.getPaquetPrincipal().estVide()) {
                recreerPaquet();
                JOptionPane.showMessageDialog(vue,
                    "Le paquet était vide.\n\n" +
                    "Un nouveau paquet a été créé pour le croupier.",
                    "Paquet recréé",
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            modele.getCroupier().jouer(modele);
            vue.getPanelPlateau().revelerCarteCroupierAvecDelai(modele);
            
            // Timer pour afficher les résultats après la révélation
            Timer timerResultats = new Timer(1000, ev -> {
                terminerManche();
            });
            timerResultats.setRepeats(false);
            timerResultats.start();
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Recrée le paquet principal quand il est vide
     */
    private void recreerPaquet() 
    {
        // Déterminer le type de paquet actuel (approximativement)
        Paquet nouveauPaquet;
        if (modele.getPaquetPrincipal().taille() == 0) {
            // Créer un nouveau jeu de 52 cartes par défaut
            nouveauPaquet = FactoryPaquet.creerJeu52();
        } else {
            nouveauPaquet = FactoryPaquet.creerJeu32();
        }
        
        nouveauPaquet.melanger();
        modele.setPaquetPrincipal(nouveauPaquet);
        
        vue.getPanelMise().setMessage("Nouveau paquet créé et mélangé !");
        
        System.out.println("Nouveau paquet créé : " + nouveauPaquet.taille() + " cartes");
    }

    /**
     * Terminer la manche et calculer les résultats
     */
    private void terminerManche() {
        mancheEnCours = false;
        vue.getPanelBoutons().setEnabledActions(false);
        
        // Créer une partie pour l'historique
        Partie partie = new Partie(
            modele.getNumeroPartie(), 
            modele.getJoueurs(), 
            modele.getCroupier(), 
            modele.getBanque()
        );
        
        // Calculer les résultats
        modele.calculerResultats(partie);
        modele.getHistorique().add(partie);
        modele.incrementerNumeroPartie();
        
        // Mettre à jour l'affichage
        vue.getPanelPlateau().setMancheTerminee(true);
        vue.getPanelPlateau().afficherEtatJeu(modele);
        vue.getPanelMise().setBanque(modele.getBanque().getSolde());
        vue.getPanelMise().setMessage("Manche terminée ! Cliquez sur LANCER pour continuer.");
        
        // Afficher le récapitulatif
        StringBuilder recap = new StringBuilder();
        recap.append("═══════════════════════════════════════\n");
        recap.append("           RÉSULTATS \n");
        recap.append("═══════════════════════════════════════\n\n");
        
        int scoreCroupier = modele.getCroupier().calculerScore();
        recap.append("Croupier : ").append(scoreCroupier);
        if (scoreCroupier > 21) {
            recap.append(" 💥 (BUST)");
        }
        recap.append("\n\n");
        recap.append("───────────────────────────────────────\n\n");
        
        for (AbstractJoueur joueur : modele.getJoueurs()) {
            int score = joueur.calculerScore();
            String icone = (joueur instanceof JoueurIA) ? "🤖" : "👤";
            recap.append(icone).append(" ").append(joueur.getNom()).append(" : ").append(score);
            
            if (score > 21) {
                recap.append(" 💥 BUST - Perdu\n");
            } else if (scoreCroupier > 21 || score > scoreCroupier) {
                recap.append(" ✅ GAGNÉ !\n");
            } else if (score == scoreCroupier) {
                recap.append(" 🤝 Égalité\n");
            } else {
                recap.append(" ❌ Perdu\n");
            }
            
            recap.append("   💰 Solde : ").append(String.format("%.2f", joueur.getSolde())).append(" €\n\n");
        }
        
        recap.append("═══════════════════════════════════════\n");
        recap.append("🏦 Banque : ").append(String.format("%.2f", modele.getBanque().getSolde())).append(" €\n");
        recap.append("═══════════════════════════════════════");
        
        JOptionPane.showMessageDialog(vue, recap.toString(), "Résultats de la manche", JOptionPane.INFORMATION_MESSAGE);
    }
}