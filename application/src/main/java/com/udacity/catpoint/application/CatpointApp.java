package com.udacity.catpoint.application;

import com.udacity.catpoint.data.InMemorySecurityRepository;
import com.udacity.catpoint.image.service.AwsImageService;
import com.udacity.catpoint.service.SecurityService;
import com.udacity.catpoint.service.SecurityServiceImpl;

import javax.swing.*;

public class CatpointApp {

    public static void main(String[] args) {
        // Create the repository
        InMemorySecurityRepository securityRepository = new InMemorySecurityRepository();

        // Create the image service
        AwsImageService imageService = new AwsImageService();

        // Create the security service
        SecurityService securityService = new SecurityServiceImpl(securityRepository, imageService);

        // Launch GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new CatpointGui(securityService, imageService));
    }
}
