package com.udacity.catpoint.application;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SensorPanel extends JPanel {

    private List<JTextField> sensorNameFields = new ArrayList<>();
    private List<JComboBox<String>> sensorTypeBoxes = new ArrayList<>();
    private List<JPanel> sensorRows = new ArrayList<>();

    public SensorPanel() {
        setLayout(new MigLayout("", "[][grow][][grow][]", "[][][]"));

        // Section title
        setBorder(BorderFactory.createTitledBorder("Sensor Management"));

        // Add new sensor input row
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(10);
        JLabel typeLabel = new JLabel("Sensor Type:");
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"DOOR", "WINDOW", "MOTION"});
        JButton addBtn = new JButton("Add New Sensor");

        sensorNameFields.add(nameField);
        sensorTypeBoxes.add(typeBox);

        add(nameLabel, "cell 0 0");
        add(nameField, "cell 1 0");
        add(typeLabel, "cell 2 0");
        add(typeBox, "cell 3 0");
        add(addBtn, "cell 4 0");

        // Container for sensor list
        JPanel sensorListPanel = new JPanel(new MigLayout("", "[][grow][][]", "[]10[]"));
        add(sensorListPanel, "wrap, span 5, growx");

        // Add example sensors
        addSensor(sensorListPanel, "Dog", "DOOR");
        addSensor(sensorListPanel, "Fish", "WINDOW");

        // Add button action
        addBtn.addActionListener(e -> {
            String sensorName = nameField.getText().trim();
            String sensorType = (String) typeBox.getSelectedItem();
            if (!sensorName.isEmpty() && sensorType != null) {
                addSensor(sensorListPanel, sensorName, sensorType);
                nameField.setText("");
                typeBox.setSelectedIndex(0);
                revalidate();
                repaint();
            }
        });
    }

    private void addSensor(JPanel sensorListPanel, String name, String type) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JLabel sensorLabel = new JLabel(name + "(" + type + "): Inactive");
        JButton activateBtn = new JButton("Activate");
        JButton removeBtn = new JButton("Remove Sensor");

        row.add(sensorLabel);
        row.add(activateBtn);
        row.add(removeBtn);

        sensorRows.add(row);
        sensorListPanel.add(row, "wrap");

        // Button actions
        activateBtn.addActionListener(e -> sensorLabel.setText(name + "(" + type + "): Active"));
        removeBtn.addActionListener(e -> {
            sensorListPanel.remove(row);
            sensorRows.remove(row);
            sensorListPanel.revalidate();
            sensorListPanel.repaint();
        });
    }
}
