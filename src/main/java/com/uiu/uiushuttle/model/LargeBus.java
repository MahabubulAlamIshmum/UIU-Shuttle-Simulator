package com.uiu.uiushuttle.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("LARGE")
public class LargeBus extends Bus {
    public LargeBus() {}
    public LargeBus(String plateNumber, int capacity, int power, int condition) {
        super(plateNumber, capacity, power, condition);
    }

    @Override
    public String getBusCategory() {
        return "LargeBus";
    }
}