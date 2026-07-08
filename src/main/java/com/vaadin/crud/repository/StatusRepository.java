package com.vaadin.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaadin.crud.entity.Status;

public interface StatusRepository extends JpaRepository<Status, Long>{

}
