package com.example.productivity_tracker_for_entrepreneurs.model;

import com.example.productivity_tracker_for_entrepreneurs.enums.UserRole;
public class  Entrepreneur extends User  {
    private String companyName;

    public Entrepreneur(int id, String nom, String email, String mdp, String companyName) {
        super(id, nom, email, mdp, UserRole.ENTREPRENEUR);
        this.companyName = companyName;
    }

    @Override
    public String getDashboardTitle() {
        return "Dashboard " + companyName;
    }
}
