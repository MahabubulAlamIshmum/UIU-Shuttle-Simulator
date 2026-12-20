package com.uiu.uiushuttle.model;

import jakarta.persistence.*;

// OOP: Abstraction + Inheritance — abstract base for all bus types
@Entity
@Table(name = "buses")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "bus_type")
public abstract class Bus implements Trackable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plateNumber;

    private int capacity;
    private int power;
    private int condition; // 0-100
    private int tripCount;

    // Encapsulation: stored privately, validated in setter
    private double latitude = 23.8759;   // UIU campus default
    private double longitude = 90.3795;

    protected Bus() {}

    protected Bus(String plateNumber, int capacity, int power, int condition) {
        this.plateNumber = plateNumber;
        this.capacity = capacity;
        this.power = power;
        this.condition = Math.max(0, Math.min(100, condition));
        this.tripCount = 0;
    }

    // OOP: Polymorphism — subclasses customize this
    public abstract String getBusCategory();

    @Override
    public double getLatitude() { return latitude; }

    @Override
    public double getLongitude() { return longitude; }

    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    @Override
    public String getTrackingLabel() {
        return plateNumber + " (" + getBusCategory() + ")";
    }

    public Long getId() { return id; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getPower() { return power; }
    public void setPower(int power) { this.power = power; }
    public int getCondition() { return condition; }
    public void setCondition(int condition) {
        this.condition = Math.max(0, Math.min(100, condition));
    }
    public int getTripCount() { return tripCount; }
    public void setTripCount(int tripCount) { this.tripCount = tripCount; }
}