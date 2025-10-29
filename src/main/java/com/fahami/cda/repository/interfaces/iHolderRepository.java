package com.fahami.cda.repository.interfaces;

import java.util.List;

import com.fahami.cda.entity.Holder;

public interface iHolderRepository {
    /**
     * Méthode pour enregistrer un nouveau client 
     * @param client Le client à enregistrer en mémoire
     * @return Le client nouvellement créé
     */
    public Holder save(Holder client);

    /**
     * Méthode pour rechercher un titulaire de compte
     * @param index L'index où se trouve le titulaire de compte
     * @return Le compte s'il est trouvé ou renvoie null
     */
    public Holder findById(int index);

    /**
     * Méthode pour supprimer un titulaire de compte
     * @param index L'index où se trouve le titulaire de compte
     */
    public void remove(int index);

    /**
     * Méthode pour mettre à jour un titulaire de compte
     * @param index L'index où se trouve le titulaire de compte
     * @param holder le nouveau titulaire à jour
     */
    public void update(int index, Holder holder);

    /**
     * Méthode pour recupérer tous les titulaires de comptes de la banque
     * @return La liste de tous les titulaires de compte de la banque
     */
    public List<Holder> findAll();
}
