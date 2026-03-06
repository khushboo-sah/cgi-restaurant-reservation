package com.cgi.restaurant.model;

public class Table {
    private int id;
    private int seats;
    private String zone;
    private boolean reserved;

    public Table() {}

    public Table(int id, int seats, String zone, boolean reserved) {
        this.id = id;
        this.seats = seats;
        this.zone = zone;
        this.reserved = reserved;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }
}