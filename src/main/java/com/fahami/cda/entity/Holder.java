package com.fahami.cda.entity;

import java.util.ArrayList;
import java.util.List;

import com.fahami.cda.entity.interfaces.iHolder;

public class Holder implements iHolder {
    private String firstname;
    private String lastname;
    private List<Account> accounts = new ArrayList<>();
    
    // Les constructeurs
    public Holder(String firstname, String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public Holder(){}

    // Les getters et setters
        public String getFirstname() {
        return this.firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public List<Account> getAccounts() {
        return this.accounts;
    }

    public void setAccounts(Account account) {
         if(!accounts.isEmpty()){
            this.accounts.clear(); // supprimer tous les comptes du détenteur
        }

        this.accounts.add(account);// ajouter un nouveau détenteur
    }


    @Override
    public String toString() {
        return "{" +
            " firstname='" + getFirstname() + "'" +
            ", lastname='" + getLastname() + "'" +
            ", accounts='" + getAccounts() + "'" +
            "}";
    }
}
