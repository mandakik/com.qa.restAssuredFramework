package com.qa.gorest.configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class ConfigManager {

    Properties prop;
    FileInputStream ip;

public Properties initProp(){
    prop = new Properties();
    try {
        ip = new FileInputStream(Objects.requireNonNull(getClass().getClassLoader().getResource("config/config.properties")).getFile());
        prop.load(ip);
    }catch (FileNotFoundException e){
        e.printStackTrace();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    return prop;
}
}
