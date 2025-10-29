package com.fahami.cda.repository;

import java.util.ArrayList;
import java.util.List;

import com.fahami.cda.entity.Account;
import com.fahami.cda.entity.Holder;
import com.fahami.cda.repository.interfaces.iHolderRepository;

public class HolderRepository implements iHolderRepository{
    public List<Holder> holdersInMemory = new ArrayList<>();

    public Holder save(Holder holder){
        holdersInMemory.add(holder);
        return holder;
    }

    public void remove(int index){
        if(holdersInMemory.size() < index){
            holdersInMemory.remove(index);
        }
    }

    public Holder findById(int index){
        if(index < holdersInMemory.size()){
           return  holdersInMemory.get(index);
        } 
        
        return null;
    } 

    public void update(int index, Holder holder){
        if(index < holdersInMemory.size()){
            holdersInMemory.set(index, holder);
        }      
    }

    public List<Holder> findAll(){
        return holdersInMemory;
    } 
}
