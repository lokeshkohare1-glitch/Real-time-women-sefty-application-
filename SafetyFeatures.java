
package com.example.womensafetyalert;

public class SafetyFeatures {

    private boolean sosEnabled;
    private boolean locationEnabled;

    public SafetyFeatures() {
        sosEnabled = true;
        locationEnabled = false;
    }

    public boolean isSosEnabled() {
        return sosEnabled;
    }

    public void setSosEnabled(boolean status) {
        sosEnabled = status;
    }

    public boolean isLocationEnabled() {
        return locationEnabled;
    }

    public void setLocationEnabled(boolean status) {
        locationEnabled = status;
    }

    public String getAppStatus() {
        return "Women Safety Application Ready";
    }
}
