package com.example.model;

public class Student {
    private String nom;
    private String prenom;
    private String email;
    private String cne;

    public Student() {}

    public Student(String nom, String prenom, String email, String cne) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cne = cne;
    }

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCne() { return cne; }
    public void setCne(String cne) { this.cne = cne; }
}