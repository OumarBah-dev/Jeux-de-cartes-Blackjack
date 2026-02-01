GUI

0 - Il faut faire dans le package "gui"

1 - A mon avis tu devrais si ce n'est pas déjà fais faire le tp9 cela t'aidera bcp avec la structuration de ces different classe

2 - En plus il faut que le code soit modulaire ne mais pas tous dans une seule classe.


3 - A mon avis il reste encore le plus gros :
 - le disign de la carte elle meme 
 - le plateua du jeu dois s'adapte a fonction du nombre de joueur (je veux dire si y a 3 trois par ex.)
 - Un bouton ANNULER (pour eventuelement annuler la partie si on ne veux pas aller jusqu'au bout)
 - Un bouton HISTORIQUE (pour voir l'historique du jeu)
 - Un bouton LANCER (qui va lancer le jeu après avoir choisi tous les parametres)



<!-- Le pattern proxy pour controler l'accès de certains joueurs -->

    ┌────────────────────┐
    │ BlackjackInterface │<<interface>>
    ├────────────────────┤
    │ Toutes les methodes│
    └────────────────────┘
               ▲
   ┌───────────┴────────────┐
   │                        │
┌────────────┐        ┌────────────────┐
│ Blackjack  │◄───────│ BlackjackProxy │
└────────────┘        └────────────────┘
                              ▲
                              │ 1 par joueur
                              │
                     ┌────────────────────┐
                     │      Joueur        │<<abstract>>
                     ├────────────────────┤
                     │ (Humain, IA, etc.) │
                     └────────────────────┘ 

En MVC

Modèle :

Carte, Paquet, Joueur, Blackjack

Vue :

BlackjackView, JoueurView (interface graphique ou texte)

Contrôleur :

BlackjackController (coordonne les actions entre la vue et le modèle)