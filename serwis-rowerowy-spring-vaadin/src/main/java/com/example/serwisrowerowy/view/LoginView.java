package com.example.serwisrowerowy.view;

import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.login.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;
import com.vaadin.flow.server.auth.*;

@Route("login")
@AnonymousAllowed
public class LoginView extends VerticalLayout {
    public LoginView() {
        LoginForm f = new LoginForm();
        f.setAction("login");
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        add(new H1("Logowanie"), f);
    }
}
