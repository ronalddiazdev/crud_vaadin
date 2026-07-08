package com.vaadin.crud.service;

import com.vaadin.crud.entity.User;

public interface UserService {

    public void save(String userName, String password);
    public void logout();

}
