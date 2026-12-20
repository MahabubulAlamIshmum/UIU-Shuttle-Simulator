package com.uiu.uiushuttle.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MINI")
public class MiniBus extends Bus {
    public MiniBus() {}
    public MiniBus(String plateNumber, int capacity, int power, int condition) {
        super(plateNumber, capacity, power, condition);
    }

    @Override
    public String getBusCategory() {
        return "MiniBus";
    }
}