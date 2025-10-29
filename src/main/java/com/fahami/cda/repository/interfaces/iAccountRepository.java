package com.fahami.cda.repository.interfaces;

import java.util.List;
import com.fahami.cda.entity.Account;

public interface iAccountRepository {
    /**
     * Méthode pour enregistrer un nouveau compte 
     * @param account Le compte à enregistrer en mémoire
     * @return Le compte nouvellement créé
     */
    public Account save(Account account);

    /**
     * Méthode pour rechercher un compte
     * @param index L'index où se trouve le compte
     * @return Le compte s'il est trouvé ou renvoie null
     */
    public Account findById(int index);

    /**
     * Méthode pour supprimer un compte
     * @param index L'index où se trouve le compte
     */
    public void remove(int index);

    /**
     * Méthode pour mettre à jour un compte
     * @param index L'index où se trouve le compte
     * @param account le nouveau compte à jour
     */
    public void update(int index, Account account);

    /**
     * Méthode pour recupérer tous les comptes de la banque
     * @return La liste de tous les comptes
     */
    public List<Account> findAll();
}
