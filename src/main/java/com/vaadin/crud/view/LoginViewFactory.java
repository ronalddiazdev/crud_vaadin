package com.vaadin.crud.view;

import org.springframework.stereotype.Component;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.textfield.TextField;

@Component
public class LoginViewFactory {

    private class LoginForm {

        private VerticalLayout root;
        private TextField userNamTextField;
        private TextField passwordTextField;
        private Button loginButton;
        private Button signupButton;

        public LoginForm init(){

            userNamTextField = new TextField("Usuario");
            passwordTextField = new TextField("Contraseña");

            loginButton = new Button("Iniciar Sesión");
            signupButton = new Button("Registrarse");

            loginButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            loginButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

            root = new VerticalLayout();
            root.setAlignItems(FlexComponent.Alignment.CENTER);
            root.setJustifyContentMode(JustifyContentMode.CENTER);
            root.setMargin(true);


            return this;
        }
        
        public VerticalLayout layout(){
            root.add(new Image("images/username.png", "Logo_username" ));
            root.add(userNamTextField, passwordTextField);
            root.add(new HorizontalLayout(loginButton, signupButton));
            return root;
        }

    }

    public VerticalLayout create(){
        return new LoginForm().init().layout();
    
    }

}
