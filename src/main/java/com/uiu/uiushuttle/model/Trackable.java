package com.uiu.uiushuttle.model;

// OOP: Abstraction / Interface — any vehicle that can report location implements this
public interface Trackable {
    double getLatitude();
    double getLongitude();
    String getTrackingLabel();
}