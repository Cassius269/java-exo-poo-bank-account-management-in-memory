package com.fahami.cda.repository.interfaces;

import java.util.List;

import com.fahami.cda.entity.Account;

public interface iAccountRepository {

    /**
     * Méthode pour déposer de l'argent dans un compte bancaire
     * @param amount la somme à déposer
     */
    public void depositMoney(double amount);

     /**
     * Méthode pour retirer de l'argent d'un compte bancaire
     * @param amount la somme à retirer
     */   
    public void withdrawMoney(double amount);

    // Les opérations du CRUD
    public Account save();
    public Account findById(int id);
    public void remove(int id);
    public List<Account> findAll();
}
