package com.fahami.cda.entity;

import java.util.List;

public class Holder {
    private String firstname;
    private String lastname;
    private List<Account> accounts;
    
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

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}
