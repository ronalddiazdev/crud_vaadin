package com.vaadin.crud.view;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class LogoLayout extends HorizontalLayout{

    private Image image;

    public LogoLayout(){
        image = new Image("images/student-logo-vector.jpg", "Logo");
        setJustifyContentMode(JustifyContentMode.CENTER);
        add(image);
    }

}
