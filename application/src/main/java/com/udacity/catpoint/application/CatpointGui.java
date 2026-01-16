package com.udacity.catpoint.application;

import com.udacity.catpoint.service.SecurityService;
import com.udacity.catpoint.service.SecurityService.ArmingStatus;
import com.udacity.catpoint.image.service.AwsImageService;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class CatpointGui extends JFrame {

    private final SecurityService securityService;
    private final AwsImageService imageService;

    private final JLabel statusLabel;
    private final JLabel dangerLabel;
    private final JLabel imageLabel;

    public CatpointGui(SecurityService securityService, AwsImageService imageService) {
        this.securityService = securityService;
        this.imageService = imageService;

        setTitle("Very Secure App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 850);
        setLayout(new MigLayout("insets 15", "[grow]", "[]10[]15[]10[]10[]20[]20[]20[]"));

        /* ---------------- TITLE ---------------- */
        JLabel title = new JLabel("Very Secure Home Security");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        add(title, "wrap");

        /* ---------------- SYSTEM STATUS ---------------- */
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        statusPanel.add(new JLabel("System Status:"));

        statusLabel = new JLabel(" ");
        statusLabel.setOpaque(true);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setVisible(false);
        statusPanel.add(statusLabel);
        add(statusPanel, "wrap");

        /* ---------------- DANGER LABEL ---------------- */
        dangerLabel = new JLabel("DANGER - CAT DETECTED");
        dangerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        dangerLabel.setVisible(false);
        add(dangerLabel, "wrap");

        /* ---------------- IMAGE ---------------- */
        imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(520, 320));
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(imageLabel, "wrap");

        /* ---------------- IMAGE BUTTONS ---------------- */
        JButton refresh = new JButton("Refresh Camera");
        JButton scan = new JButton("Scan Picture");

        refresh.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                imageService.uploadImage(file);
                updateImage(imageService.getLatestImage(), false);

                // Reset labels
                statusLabel.setVisible(false);
                dangerLabel.setVisible(false);
            }
        });

        scan.addActionListener(e -> scanImage());

        JPanel imageButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        imageButtons.add(refresh);
        imageButtons.add(scan);
        add(imageButtons, "wrap");

        /* ---------------- SYSTEM CONTROL ---------------- */
        add(createControlPanel(), "wrap");

        /* ---------------- SENSOR MANAGEMENT ---------------- */
        JLabel sensorTitle = new JLabel("Sensor Management");
        sensorTitle.setFont(new Font("Arial", Font.BOLD, 22));
        add(sensorTitle, "wrap");

        JPanel addSensorPanel = new JPanel(new MigLayout("", "[][150][][120]", "[]10[]"));
        addSensorPanel.add(new JLabel("Name:"));
        addSensorPanel.add(new JTextField(15));
        addSensorPanel.add(new JLabel("Sensor Type:"));
        addSensorPanel.add(new JComboBox<>(new String[]{"DOOR", "WINDOW", "MOTION"}), "wrap");
        addSensorPanel.add(new JButton("Add New Sensor"), "span 4");
        add(addSensorPanel, "wrap");

        JPanel sensorListPanel = new JPanel(new MigLayout("", "[250][100][150]", "[]10[]"));
        sensorListPanel.add(new JLabel("Dog(DOOR): Inactive"));
        sensorListPanel.add(new JButton("Activate"));
        sensorListPanel.add(new JButton("Remove Sensor"), "wrap");
        sensorListPanel.add(new JLabel("Fish(WINDOW): Inactive"));
        sensorListPanel.add(new JButton("Activate"));
        sensorListPanel.add(new JButton("Remove Sensor"));
        add(sensorListPanel, "wrap");

        setVisible(true);
    }

    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JButton disarmed = new JButton("Disarmed");
        JButton home = new JButton("Armed - At Home");
        JButton away = new JButton("Armed - Away");

        home.setBackground(new Color(201, 189, 59));

        disarmed.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.DISARMED));
        home.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.ARMED_HOME));
        away.addActionListener(e ->
                securityService.setArmingStatus(ArmingStatus.ARMED_AWAY));

        controlPanel.add(disarmed);
        controlPanel.add(home);
        controlPanel.add(away);

        return controlPanel;
    }

    private void scanImage() {
        BufferedImage img = imageService.getLatestImage();
        if (img == null) {
            JOptionPane.showMessageDialog(this, "Please upload an image first!");
            return;
        }

        boolean catDetected = imageService.isCatDetected();
        updateImage(img, catDetected);

        statusLabel.setVisible(true);
        dangerLabel.setVisible(true);

        if (catDetected) {
            dangerLabel.setText("Danger - Cat Detected");
            dangerLabel.setForeground(Color.BLACK);
            statusLabel.setText("Awooga!");
            statusLabel.setBackground(Color.RED);
        } else {
            dangerLabel.setText("Camera Feed - No Cats Detected");
            dangerLabel.setForeground(Color.BLACK);
            statusLabel.setText("Cool and Good");
            statusLabel.setBackground(Color.GREEN);
        }
    }

    private void updateImage(BufferedImage image, boolean drawRectangle) {
        if (image == null) {
            imageLabel.setIcon(null);
            return;
        }

        BufferedImage display = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g = display.createGraphics();
        g.drawImage(image, 0, 0, null);

        if (drawRectangle) {
            g.setColor(Color.RED);
            g.setStroke(new BasicStroke(4));
            g.drawRect(image.getWidth() / 4, image.getHeight() / 4,
                    image.getWidth() / 2, image.getHeight() / 2);
        }
        g.dispose();

        Image scaled = display.getScaledInstance(520, 320, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaled));
    }
}
