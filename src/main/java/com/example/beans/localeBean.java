package com.example.beans;

import javax.annotation.ManagedBean;
import javax.enterprise.context.SessionScoped;
import javax.faces.context.FacesContext;
import java.util.Locale;


@ManagedBean
@SessionScoped
public class localeBean {
    private Locale locale = Locale.ENGLISH;

    public Locale getLocale() {
        return locale;
    }

    public void changeToFR(){

        locale = Locale.FRENCH;
        FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);

    }

    public void changeToEN(){

        locale = Locale.ENGLISH;
        FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);

    }

    public void changeToAR(){

        locale = new Locale("ar");
        FacesContext.getCurrentInstance().getViewRoot().setLocale(locale);

    }
}
