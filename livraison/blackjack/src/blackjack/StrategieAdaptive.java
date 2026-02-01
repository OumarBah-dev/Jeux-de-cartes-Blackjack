package blackjack;

public class StrategieAdaptive implements StrategieIA {
    
    public StrategieAdaptive() {
        
    }

    @Override
    public Actions deciderAction(AbstractJoueur joueur, Blackjack jeu) {
        int total = joueur.getMain().calculerScore();
        int carteCroupier = jeu.getCarteVisibleCroupier();
        boolean mainMolle = joueur.getMain().contientAsCompte11();

        // Main molle c-à-d As est compté comme 11
        if (mainMolle) {
            if (total >= 19) return Actions.RESTER; // molle 19, 20, 21

            if (total == 18) {
                if (carteCroupier >= 9) return Actions.TIRER;
                if (carteCroupier >= 3 && carteCroupier <= 6) return Actions.DOUBLER;
                return Actions.RESTER;
            }

            if (total >= 15 && total <= 17) {
                if (carteCroupier >= 4 && carteCroupier <= 6) return Actions.DOUBLER;
                return Actions.TIRER;
            }

            if (total == 13 || total == 14) {
                if (carteCroupier == 5 || carteCroupier == 6) return Actions.DOUBLER;
                return Actions.TIRER;
            }

            return Actions.TIRER;
        }

        // Main dure 
        if (total >= 17) return Actions.RESTER;

        if (total >= 13 && carteCroupier <= 6) return Actions.RESTER;

        if (total == 12) {
            if (carteCroupier >= 4 && carteCroupier <= 6)
                return Actions.RESTER;
            return Actions.TIRER;
        }

        if (total == 11) return Actions.DOUBLER;
        if (total == 10 && carteCroupier < 10) return Actions.DOUBLER;
        if (total == 9 && carteCroupier >= 3 && carteCroupier <= 6) return Actions.DOUBLER;

        return Actions.TIRER;
    }


    
}
