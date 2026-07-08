package com.vaadin.crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Status {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long id;
    private String name;

    public Status(){

    }

    public Status(String name) {
        this.name = name;
    
    }

    public String getName(){
        return name;
    }

    public void setName(String name ){
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }


}
