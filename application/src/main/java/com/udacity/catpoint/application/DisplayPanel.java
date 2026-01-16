package com.udacity.catpoint.application;

import com.udacity.catpoint.data.AlarmStatus;
import com.udacity.catpoint.data.ArmingStatus;
import com.udacity.catpoint.data.Sensor;
import com.udacity.catpoint.service.StatusListener;

import javax.swing.*;
import java.awt.*;

public class DisplayPanel extends JPanel implements StatusListener {

    private JLabel statusLabel;

    public DisplayPanel() {
        setLayout(new BorderLayout());
        statusLabel = new JLabel("System Status: NO ALARM");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(statusLabel, BorderLayout.CENTER);
    }

    public void sensorAdded(Sensor sensor) {
        System.out.println("Sensor added: " + sensor.getName());
    }

    public void sensorRemoved(Sensor sensor) {
        System.out.println("Sensor removed: " + sensor.getName());
    }

    @Override
    public void catDetected(boolean cat) {
        if (cat) {
            statusLabel.setText("Danger: Cat Detected!");
            statusLabel.setForeground(Color.RED);
        } else {
            statusLabel.setText("System Status: NO ALARM");
            statusLabel.setForeground(Color.BLACK);
        }
    }

    @Override
    public void armingStatusChanged(ArmingStatus status) {
        // Update UI when arming status changes
        statusLabel.setText("System Status: " + status.getDescription());
        statusLabel.setForeground(Color.BLUE); // optional color for arming change
    }

    public void statusChanged(AlarmStatus alarmStatus, ArmingStatus armingStatus) {
        statusLabel.setText(alarmStatus.getDescription() + " | " + armingStatus.getDescription());
        statusLabel.setForeground(alarmStatus.getColor());
    }
}
