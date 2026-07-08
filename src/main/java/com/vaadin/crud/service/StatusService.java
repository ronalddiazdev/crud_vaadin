package com.vaadin.crud.service;

import java.util.List;

import com.vaadin.crud.entity.Status;


public interface StatusService {

    public void save(Status status);
    public List<Status> findAll();
    public Status findById(Long id);
    public void deleteById(Long id);

}
