package com.vaadin.crud.view;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Inicio de Sesión")
@Route("/login")
public class LoginView extends VerticalLayout{

    public LoginView(LoginViewFactory loginViewFactory){
        add(loginViewFactory.create());
    }

}
