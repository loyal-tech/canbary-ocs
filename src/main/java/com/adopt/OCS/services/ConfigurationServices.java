package com.adopt.OCS.services;


import com.adopt.OCS.entity.ConfigurationService;
import com.adopt.OCS.kafka.message.SaveClientServMessge;

public interface ConfigurationServices {

    void addUpdateConfiguration(SaveClientServMessge message);

    ConfigurationService addConfigurationService(SaveClientServMessge message);

    ConfigurationService updateConfigurationService(SaveClientServMessge message, ConfigurationService configurationService);
}
