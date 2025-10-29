package com.fahami.cda.entity;

import java.util.ArrayList;
import java.util.List;

import com.fahami.cda.entity.interfaces.iAccount;
import java.util.Objects;


public class Account implements iAccount {
    private String number;
    private List<Holder> holders = new ArrayList<>();
    private Double balance;

    // Les constructeurs
    public Account(String number, Holder holder, Double balance){
        this.number = number;
        this.holders.add(holder);
        this.balance = balance;
    }
    
    public Account(String number, Holder holder){
        this.number = number;
        this.holders.add(holder);
        this.balance = 0.0;
    }

    // Les getters et setters 
      public String getNumber() {
        return this.number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<Holder> getHolders() {
        return this.holders;
    }

    public void setHolders(Holder holder) {
        if(!holders.isEmpty()){
            this.holders.clear(); // supprimer tous les détenteurs d'un compte s'
        }

        this.holders.add(holder); // ajouter un nouveau détenteur
    }

    public Double getBalance() {
        return this.balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }


   @Override
    public String toString() {
    return "Account{" +
        "number='" + number + '\'' +
        ", holdersCount=" + holders.size() +
        ", balance=" + balance +
        '}';
}


    // Surcharge des méthodes de l'interface iAccount
    @Override
    public String displayInfos(){
        return toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Account account = (Account) o;
        return Objects.equals(number, account.number);
    }

    public void depositMoney(double amount){
        this.balance += amount;
    }

    public void withdrawMoney(double amount){
        this.balance -= amount;
    }

    public void addHolder(Holder holder){
       if (!holders.contains(holder)) {
        holders.add(holder);
        if (!holder.getAccounts().contains(this)) {
            holder.getAccounts().add(this);
        }
    }
    }
}
