package com.mycompany.campusfoodsystem.model;

public class Location {
    private int locationId;
    private String name;
    private double latitude;
    private double longitude;
    private String reference;

    public int getLocationId() { return locationId; }
    public void setLocationId(int locationId) { this.locationId = locationId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
}
