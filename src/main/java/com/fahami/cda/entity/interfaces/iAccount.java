package com.fahami.cda.entity.interfaces;

public interface iAccount {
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
}
