package com.udacity.catpoint.service;

import com.udacity.catpoint.data.InMemorySecurityRepository;
import com.udacity.catpoint.data.Sensor;
import com.udacity.catpoint.data.SensorStatus;
import com.udacity.catpoint.data.SensorType;
import com.udacity.catpoint.image.service.ImageService;

import java.awt.image.BufferedImage;

public class SecurityServiceTest {

    public static void main(String[] args) {
        SecurityServiceTest test = new SecurityServiceTest();
        test.runAllTests();
    }

    private void runAllTests() {
        testSensorActivated_whenSystemArmed_setsPendingAlarm();
        testSensorActivated_whenPendingAlarm_setsAlarm();
        testSensorDeactivated_whenPendingAlarm_clearsAlarm();
        testDisarmingSystem_clearsAlarm();
        testCatDetected_whenArmedHome_triggersAlarm();
        testCatNotDetected_noAlarm();
        System.out.println("All tests completed.");
    }

    private void testSensorActivated_whenSystemArmed_setsPendingAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return false; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return false; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        Sensor sensor = new Sensor("door1", SensorType.DOOR);
        sensor.setStatus(SensorStatus.INACTIVE);
        securityService.addSensor(sensor);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.changeSensorState(sensor, true);

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.PENDING_ALARM
                : "Test failed: sensorActivated_whenSystemArmed_setsPendingAlarm";
        System.out.println("Passed: sensorActivated_whenSystemArmed_setsPendingAlarm");
    }

    private void testSensorActivated_whenPendingAlarm_setsAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return false; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return false; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        Sensor sensor = new Sensor("door1", SensorType.DOOR);
        sensor.setStatus(SensorStatus.INACTIVE);
        securityService.addSensor(sensor);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.changeSensorState(sensor, true); // Pending
        securityService.changeSensorState(sensor, true); // Should trigger ALARM

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.ALARM
                : "Test failed: sensorActivated_whenPendingAlarm_setsAlarm";
        System.out.println("Passed: sensorActivated_whenPendingAlarm_setsAlarm");
    }

    private void testSensorDeactivated_whenPendingAlarm_clearsAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return false; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return false; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        Sensor sensor = new Sensor("door1", SensorType.DOOR);
        sensor.setStatus(SensorStatus.INACTIVE);
        securityService.addSensor(sensor);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.changeSensorState(sensor, true); // Pending
        securityService.changeSensorState(sensor, false); // Deactivate

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.NO_ALARM
                : "Test failed: sensorDeactivated_whenPendingAlarm_clearsAlarm";
        System.out.println("Passed: sensorDeactivated_whenPendingAlarm_clearsAlarm");
    }

    private void testDisarmingSystem_clearsAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return false; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return false; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        Sensor sensor = new Sensor("door1", SensorType.DOOR);
        sensor.setStatus(SensorStatus.INACTIVE);
        securityService.addSensor(sensor);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.changeSensorState(sensor, true); // Pending
        securityService.setArmingStatus(SecurityService.ArmingStatus.DISARMED);

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.NO_ALARM
                : "Test failed: disarmingSystem_clearsAlarm";
        System.out.println("Passed: disarmingSystem_clearsAlarm");
    }

    private void testCatDetected_whenArmedHome_triggersAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return true; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return true; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.processImage();

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.ALARM
                : "Test failed: catDetected_whenArmedHome_triggersAlarm";
        System.out.println("Passed: catDetected_whenArmedHome_triggersAlarm");
    }

    private void testCatNotDetected_noAlarm() {
        InMemorySecurityRepository repository = new InMemorySecurityRepository();

        ImageService imageService = new ImageService() {
            public boolean isCatDetected() { return false; }
            public boolean imageContainsCat(BufferedImage image, float confidenceThreshold) { return false; }
            public void uploadImage(java.io.File file) {}
            public BufferedImage getLatestImage() { return null; }
        };

        SecurityServiceImpl securityService = new SecurityServiceImpl(repository, imageService);

        securityService.setArmingStatus(SecurityService.ArmingStatus.ARMED_HOME);
        securityService.processImage();

        assert securityService.getAlarmStatus() == SecurityService.AlarmStatus.NO_ALARM
                : "Test failed: catNotDetected_noAlarm";
        System.out.println("Passed: catNotDetected_noAlarm");
    }
}
