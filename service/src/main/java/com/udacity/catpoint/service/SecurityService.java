package com.udacity.catpoint.service;

import com.udacity.catpoint.data.Sensor;
import com.udacity.catpoint.data.SensorStatus;
import com.udacity.catpoint.image.service.ImageService;

import java.util.HashSet;
import java.util.Set;

public abstract class SecurityService {

    protected final ImageService imageService;

    // ===== ENUMS =====
    public enum AlarmStatus {
        NO_ALARM,
        PENDING_ALARM,
        ALARM
    }

    public enum ArmingStatus {
        DISARMED,
        ARMED_HOME,
        ARMED_AWAY
    }

    // ===== FIELDS =====
    protected ArmingStatus armingStatus = ArmingStatus.DISARMED;
    protected AlarmStatus alarmStatus = AlarmStatus.NO_ALARM;

    protected final Set<Sensor> sensors = new HashSet<>();

    // ===== CONSTRUCTOR =====
    public SecurityService(ImageService imageService) {
        this.imageService = imageService;
    }

    // ===== ABSTRACT METHODS =====
    public abstract boolean isCatDetected();

    public abstract void setArmingStatus(ArmingStatus armingStatus);

    public abstract void changeSensorState(Sensor sensor, boolean active);

    public abstract void processImage();

    public abstract Set<Sensor> getSensors();

    // ===== GETTER =====
    public AlarmStatus getAlarmStatus() {
        return alarmStatus;
    }

    // ===== SENSOR MANAGEMENT =====
    public void addSensor(Sensor sensor) {
        sensors.add(sensor);
    }

    public void removeSensor(Sensor sensor) {
        sensors.remove(sensor);
    }

    public void updateSensor(Sensor sensor) {
        // optional
    }
}
