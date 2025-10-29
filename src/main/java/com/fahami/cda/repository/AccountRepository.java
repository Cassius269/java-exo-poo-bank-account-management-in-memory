package com.fahami.cda.repository;

import java.util.ArrayList;
import java.util.List;

import com.fahami.cda.entity.Account;
import com.fahami.cda.repository.interfaces.iAccountRepository;

public class AccountRepository implements iAccountRepository {
    public List<Account> accountsInMemory = new ArrayList<>();

    public Account save(Account account){
        accountsInMemory.add(account);
        return account;
    }

    public void remove(int index){
        if(accountsInMemory.size() < index){
            accountsInMemory.remove(index);
        }
    }

    public Account findById(int index){
        if(index < accountsInMemory.size()){
           return  accountsInMemory.get(index);
        } 
        
        return null;
    } 

    public void update(int index, Account account){
        if(index < accountsInMemory.size()){
            accountsInMemory.set(index, account);
        }      
    }

    public List<Account> findAll(){
        return accountsInMemory;
    } 
}
