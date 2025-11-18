package com.mycompany.project_pbo;

public class Customer extends User {
    private String phone;

    public Customer(String id, String nama, String email, String phone) {
        super(id, nama, email);
        this.phone = phone;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String getRole() {
        return "Customer";
    }

    public void makeReservation() {
    }
}