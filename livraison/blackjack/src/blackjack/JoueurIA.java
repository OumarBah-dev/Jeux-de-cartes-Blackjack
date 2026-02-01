package blackjack;

import cartes.*;

public class JoueurIA extends AbstractJoueur {
    private StrategieIA strategie;

    /**
     * Constructeur pour le joueur IA
     * @param nom       le nom de joueur   
     * @param main      la main du joueur
     * @param solde     le solde du joueur
     * @param strategie la strategie à utiliser
    */
    public JoueurIA(String nom, Paquet main, double solde, StrategieIA strategie) {
        super(nom, main, solde, false);
        this.strategie = strategie;
    }

    public StrategieIA getStrategie() {
        return this.strategie;
    }
    
    /** 
     * La méthode du jeu pour le joueur IA
     * @param jeu le jeu blackjack
    */
    @Override
    public void jouer(Blackjack jeu) {
        Actions action;
        Carte carte;
        if (getMise() == 0) {
            double mise = Math.min(10, getSolde());
            miser(mise);
            System.out.println(getNom() + " mise : " + getMise() + "€");
        }
        
        do {
            int score = getMain().calculerScore();
            if (score >= 21) break;

            action = strategie.deciderAction(this, jeu);

            switch (action) {
                case TIRER:
                    carte = jeu.getPaquetPrincipal().tirerRandom();
                    if (carte != null) {
                        recevoirCarte(carte);
                        System.out.println(getNom() + " tire : " + carte);
                    }
                    break;
                case DOUBLER:
                    if (getSolde() >= getMise()) {  // Vérifiez que l'IA a suffisamment de solde pour doubler
                        miser(getMise());  // Doubler la mise
                        carte = jeu.getPaquetPrincipal().tirerRandom();
                        if (carte != null) {
                            recevoirCarte(carte);
                            System.out.println(getNom() + " double et tire : " + carte);
                        }
                    } else {
                        System.out.println(getNom() + " ne peut pas doubler car elle n'a pas assez de solde.");
                    }
                    return;

                case RESTER: 
                    System.out.println(getNom() + " reste avec un score de " + score);
                    break;
            
                default:
                    break;
            }

        } while (getMain().calculerScore() < 21 && action == Actions.TIRER);
    }

    @Override
    public void perdre() {
        super.perdre(); 
    }


}
