package com.example.productivity_tracker_for_entrepreneurs.model;
import com.example.productivity_tracker_for_entrepreneurs.enums.UserRole;
public abstract class User {
    private int id;
    private String nom;
    private String email;
    private String motDePasse;
    private UserRole role;

    public User(int id, String nom, String email, String motDePasse, UserRole role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
}
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public UserRole getRole() { return role; }

    public abstract String getDashboardTitle();
}