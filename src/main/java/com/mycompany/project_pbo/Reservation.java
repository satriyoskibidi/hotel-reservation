package com.mycompany.project_pbo;

import java.time.LocalDate;
import java.util.Objects;

public class Reservation {
    private int id;
    private int userId;       // FK -> users.id_user
    private int roomId;       // FK -> rooms.id_room
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalPrice;
    private String status;    // "Booked", "Cancelled", "Completed"

    public Reservation() {}

    public Reservation(int id, int userId, int roomId, LocalDate checkIn, LocalDate checkOut, double totalPrice, String status) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Reservation(int userId, int roomId, LocalDate checkIn, LocalDate checkOut, double totalPrice, String status) {
        this.userId = userId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }

    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation that = (Reservation) o;
        return id == that.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Reservation{id=" + id + ", userId=" + userId + ", roomId=" + roomId +
               ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", totalPrice=" + totalPrice +
               ", status='" + status + "'}";
    }
}

