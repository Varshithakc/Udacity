package com.udacity.catpoint.service;

import com.udacity.catpoint.data.ArmingStatus;
import com.udacity.catpoint.data.Sensor;

public interface StatusListener {
    void catDetected(boolean cat);
    void armingStatusChanged(ArmingStatus status);

    // Add these methods
    void sensorAdded(Sensor sensor);
    void sensorRemoved(Sensor sensor);
}
