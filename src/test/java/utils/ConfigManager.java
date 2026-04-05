package utils;


import configbuilder.PropertyConfig;
import lombok.Getter;
import org.aeonbits.owner.ConfigFactory;

public class ConfigManager {

    @Getter
    private static final PropertyConfig config =
            ConfigFactory.create(PropertyConfig.class);

}