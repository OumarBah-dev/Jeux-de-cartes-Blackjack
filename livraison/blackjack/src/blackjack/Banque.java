package blackjack;

/**
 * La banque gère l’argent du jeu pour les mises
*/
public class Banque {
    private double solde;

    /**
     * Constructeur 
     * @param soldeInitial initialement dans la banque
    */
    public Banque(double soldeInitial) {
        this.solde = soldeInitial;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
    
    /**
     * Fait l'ajout a la banque
     * @param montant à ajouter à la banque
    */
    public void ajouter(double montant) {
        if (montant < 0) {
            System.out.println("Désolé montant négatif non autorisé !");
            return;
        }
        solde += montant;
    }

    /**
     * Retire l'argent perdu
     * @param montant à retirer de la banque
    */
    public void retirer(double montant) {
        if (montant < 0) {
            System.out.println("Désolé retrait négatif non autorisé !");
            return;
        }
        if (montant > solde) {
            System.out.println("Attention !!! retrait supérieur au solde");
        }
        solde -= montant;
    }
}
