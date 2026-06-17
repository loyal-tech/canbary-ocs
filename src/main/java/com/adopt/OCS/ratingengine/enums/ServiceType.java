package com.adopt.OCS.ratingengine.enums;

public enum ServiceType {
    VOICE("Voice Call Service"),
    DATA("Data Service"),
    SMS("SMS Service"),
    VIDEO("Video Call Service"),
    BUNDLE("Bundle Service"),
    MMS("MMS Service"),
    ROAMING_VOICE("Roaming Voice"),
    ROAMING_DATA("Roaming Data"),
    INTERNATIONAL("International Service");

    private final String description;

    ServiceType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
