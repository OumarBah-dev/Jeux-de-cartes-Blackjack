package view;

import javax.swing.*;

public class DialogConfirmation extends JDialog {
    private boolean confirme = false;

    public DialogConfirmation(JFrame parent) {
        super(parent, "⚠ Confirmation", true);
        
        int result = JOptionPane.showConfirmDialog(
            parent,
            "Voulez-vous vraiment abandonner la partie en cours ?\n\n" +
            "⚠ Attention : Toutes les mises seront perdues !",
            "Confirmation d'abandon",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        confirme = (result == JOptionPane.YES_OPTION);
    }

    public boolean confirmer() {
        return confirme;
    }
}