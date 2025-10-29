package com.fahami.cda.entity.interfaces;

import com.fahami.cda.entity.Holder;

public interface iAccount {
     /**
     * Méthode pour déposer de l'argent dans un compte bancaire
     * @param amount La somme à déposer
     */
    public void depositMoney(double amount);

    /**
     * Méthode pour retirer de l'argent d'un compte bancaire
     * @param amount la somme à retirer
     */   
    public void withdrawMoney(double amount);

    /**
     * Méthode pour afficher les informations d'un compte bancaire
     * @return Les informations du compte
     */
    public String displayInfos();

     /**
     * Méthode pour comparer deux comptes bancaires
      * @param o Le compte à comparer avec le compte courant
      * @return True si deux comptes ont le même numéro, False si ils ont des numéros differents
      */
    public boolean equals(Object o);

    /**
     * Méthode pour ajouter un nouveau titulaire à un compte
     * @param holder Le nouveau titulaire supplémentaire du compte
     */
    public void addHolder(Holder holder);
}
