package com.vaadin.crud.service.imp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vaadin.crud.entity.Status;
import com.vaadin.crud.repository.StatusRepository;
import com.vaadin.crud.service.StatusService;

@Service
public class StatusServiceImpl implements StatusService{

    private final StatusRepository statusRepository;

    public StatusServiceImpl(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }


    @Override
    public void save(Status status) {
       statusRepository.save(status);
    }

    @Override
    public List<Status> findAll() {
        return statusRepository.findAll();
    }

    @Override
    public Status findById(Long id) {
        return statusRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        statusRepository.deleteById(id);
    }

    

}
