package com.mycompany.project_pbo;

public class Admin extends User {
    public Admin(String id, String nama, String email) {
        super(id, nama, email);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    public void manageSystem() {
    }
}