package com.vaadin.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaadin.crud.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
    User findByUsername(String username);
}
