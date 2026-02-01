package blackjack;

import javax.swing.*;
import view.VueBlackjackGUI;

/**
 * Classe principale pour lancer l'interface graphique du jeu de Blackjack
*/
public class MainGUI {
    
    public static void main(String[] args) {
        // Utiliser le look and feel du système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Lancer l'interface graphique dans le thread EDT
        SwingUtilities.invokeLater(() -> {
            VueBlackjackGUI vue = new VueBlackjackGUI();
            vue.setVisible(true);
            
            // Message de bienvenue
            JOptionPane.showMessageDialog(vue,
                "BIENVENUE AU JEU BLACKJACK !\n\n" +
                "Instructions :\n" +
                "1. Cliquez sur LANCER pour configurer la partie\n" +
                "2. Choisissez le type de jeu et le nombre de joueurs\n" +
                "3. Placez vos mises et jouez !\n\n" +
                "Règles :\n" +
                "- Approchez-vous de 21 sans dépasser\n" +
                "- Le croupier tire jusqu'à 17\n" +
                "- Vous pouvez TIRER, RESTER ou DOUBLER\n\n" +
                "Bonne chance !",
                "♠ ♥ ♥ Blackjack ♥ ♥ ♠",
                JOptionPane.INFORMATION_MESSAGE);
        });
    }
}