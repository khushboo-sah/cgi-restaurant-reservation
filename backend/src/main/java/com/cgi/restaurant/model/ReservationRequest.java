package com.cgi.restaurant.model;

public class ReservationRequest {
    private int people;
    private String zone;
    private String preference;

    public ReservationRequest() {}

    public int getPeople() {
        return people;
    }

    public void setPeople(int people) {
        this.people = people;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public String getPreference() {
        return preference;
    }

    public void setPreference(String preference) {
        this.preference = preference;
    }
}