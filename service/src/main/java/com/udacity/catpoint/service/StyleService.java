package com.udacity.catpoint.service;

import javax.swing.*;
import java.awt.*;

public class StyleService {

    public void applyButtonStyle(JButton button) {
        button.setBackground(Color.DARK_GRAY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }
}
