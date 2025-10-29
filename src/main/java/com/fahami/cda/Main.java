package com.fahami.cda;

import com.fahami.cda.entity.Account;
import com.fahami.cda.entity.Holder;
import com.fahami.cda.repository.AccountRepository;
import com.fahami.cda.repository.HolderRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Les repertoires
        AccountRepository accountRepository = new AccountRepository();
        HolderRepository holderRepository = new HolderRepository();

        // Créer deux objets utilisateurs
        Holder sara = new Holder();
        sara.setFirstname("Sara");
        sara.setLastname("DUPONT");

        Holder bernard = new Holder("Bernard", "YVES");

        // Créer deux objets comptes
        Account accountSara = new Account("123456789", sara);
        accountSara.setBalance(10.0);

        Account accountBernard = new Account("1564949F", bernard);
        accountBernard.setBalance(500.0);

        accountBernard.addHolder(sara);
        
        // Enregistrer en mémoire les titulaires et les comptes
        holderRepository.save(bernard);
        holderRepository.save(sara);

        accountRepository.save(accountSara);
        accountRepository.save(accountBernard);

        IO.println("test");
        IO.println(accountRepository.findAll());
        IO.println(holderRepository.findAll());
    }
}