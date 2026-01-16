package com.udacity.catpoint.service;

import com.udacity.catpoint.data.SecurityRepository;
import com.udacity.catpoint.data.Sensor;
import com.udacity.catpoint.data.AlarmStatus;
import com.udacity.catpoint.data.SensorStatus;
import com.udacity.catpoint.image.service.ImageService;

import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SecurityServiceImpl extends SecurityService {

    private final SecurityRepository securityRepository;
    private final Set<Sensor> sensors;

    public SecurityServiceImpl(SecurityRepository securityRepository, ImageService imageService) {
        super(imageService);
        this.securityRepository = securityRepository;
        this.sensors = Collections.synchronizedSet(new HashSet<>(securityRepository.getSensors()));
    }

    @Override
    public boolean isCatDetected() {
        return imageService.isCatDetected();
    }

    @Override
    public void setArmingStatus(ArmingStatus newStatus) {
        this.armingStatus = newStatus;

        if (armingStatus != ArmingStatus.DISARMED) {
            synchronized (sensors) {
                for (Sensor sensor : sensors) {
                    sensor.setStatus(SensorStatus.INACTIVE);
                }
            }
        }

        if (armingStatus == ArmingStatus.ARMED_HOME && isCatDetected()) {
            alarmStatus = AlarmStatus.ALARM;
        }
    }

    @Override
    public void changeSensorState(Sensor sensor, boolean active) {
        if (armingStatus == ArmingStatus.DISARMED) {
            alarmStatus = AlarmStatus.NO_ALARM;
            return;
        }

        sensor.setStatus(active ? SensorStatus.ACTIVE : SensorStatus.INACTIVE);

        if (alarmStatus == AlarmStatus.ALARM) return;

        boolean anyActive;
        synchronized (sensors) {
            anyActive = sensors.stream()
                    .anyMatch(s -> s.getStatus() == SensorStatus.ACTIVE);
        }

        if (active) {
            if (alarmStatus == AlarmStatus.NO_ALARM) {
                alarmStatus = AlarmStatus.PENDING_ALARM;
            } else if (alarmStatus == AlarmStatus.PENDING_ALARM) {
                alarmStatus = AlarmStatus.ALARM;
            }
        } else {
            if (!anyActive && alarmStatus == AlarmStatus.PENDING_ALARM) {
                alarmStatus = AlarmStatus.NO_ALARM;
            }
        }
    }

    @Override
    public void processImage() {
        boolean catDetected = isCatDetected();

        if (catDetected && armingStatus == ArmingStatus.ARMED_HOME) {
            alarmStatus = AlarmStatus.ALARM;
            return;
        }

        boolean anyActive;
        synchronized (sensors) {
            anyActive = sensors.stream()
                    .anyMatch(s -> s.getStatus() == SensorStatus.ACTIVE);
        }

        if (!anyActive) {
            alarmStatus = AlarmStatus.NO_ALARM;
        }
    }

    @Override
    public Set<Sensor> getSensors() {
        synchronized (sensors) {
            return Collections.unmodifiableSet(new HashSet<>(sensors));
        }
    }
}
