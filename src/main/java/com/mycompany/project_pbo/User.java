package com.mycompany.project_pbo;

public abstract class User {
    private String id;
    private String nama;
    private String email;

    public User(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("%s[id=%s, nama=%s, email=%s]", getRole(), id, nama, email);
    }
}