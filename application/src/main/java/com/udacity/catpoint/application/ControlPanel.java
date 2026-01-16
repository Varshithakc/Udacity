package com.udacity.catpoint.application;

import com.udacity.catpoint.service.SecurityService;
import com.udacity.catpoint.service.SecurityService.ArmingStatus;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    public ControlPanel(SecurityService securityService) {
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JButton home = new JButton("Arm Home");
        JButton away = new JButton("Arm Away");
        JButton disarm = new JButton("Disarm");

        home.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.ARMED_HOME));

        away.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.ARMED_AWAY));

        disarm.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.DISARMED));

        add(new JLabel("System Control:"));
        add(home);
        add(away);
        add(disarm);
    }
}
