package observer;

/**
 * L'interface EcouteurPaquet ou EcouteurModele qui implement la methode
 * qui va metre a jour le modele
*/
public interface EcouteurModele {
    /**
     * Methode qui met a jour l'objet.
     * @param source La source de l'obejt.
    */
    public void modeleMisAJour(Object source);
}