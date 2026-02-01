package blackjack;

public interface BlackjackInterface{
    void distribuerCartes();
    void jouerTour();
    void calculerScores();
    void afficherResultats();
    AbstractJoueur getGagnant();
}