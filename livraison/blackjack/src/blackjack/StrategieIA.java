package blackjack;

/*
 * L'interface qui gére la decision pour l'IA
*/
public interface StrategieIA 
{
    /**
     * Permet de prendre la decision
     * @param joueur    le joueur
     * @param jeu       le jeu blackjack
     * @return          l'ensemble des actions
    */
    public Actions deciderAction(AbstractJoueur joueur, Blackjack jeu);
}
