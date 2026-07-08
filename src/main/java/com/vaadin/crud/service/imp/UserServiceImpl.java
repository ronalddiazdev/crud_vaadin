package com.vaadin.crud.service.imp;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Service;

import com.vaadin.crud.entity.User;
import com.vaadin.crud.repository.UserRepository;
import com.vaadin.crud.service.UserService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinServletRequest;

@Service
public class UserServiceImpl implements UserService, UserDetailsService{

    private final UserRepository userRepository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username);
    }

    @Override
    public void save(String userName, String password) {
       User user = new User();
       user.setUserName(userName);
      // user.setPassword(bCryptPasswordEncoder.encode(password));
       
    }

    @Override
    public void logout() {
       UI.getCurrent().getPage().setLocation("/login");
       var logoutHandler = new SecurityContextLogoutHandler();
       logoutHandler.logout(VaadinServletRequest.getCurrent().getHttpServletRequest(), null, null);
    }

}
