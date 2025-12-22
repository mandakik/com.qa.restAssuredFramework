package com.qa.gorest.configuration;

import com.qa.gorest.frameworkExceptions.APIFrameworkException;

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

        try{
            String envName = System.getProperty("env");
            if(envName == null){
                System.out.println("no environment is provided, hence running on QA environment");
                ip = new FileInputStream(Objects.requireNonNull(getClass().getClassLoader().getResource("config/qa.config.properties")).getFile());
            }else {
                switch (envName.toLowerCase()) {
                    case "qa":
                        ip = new FileInputStream(Objects.requireNonNull(getClass().getClassLoader().getResource("config/qa.config.properties")).getFile());
                        break;
                    case "prod":
                        ip = new FileInputStream(Objects.requireNonNull(getClass().getClassLoader().getResource("config/prod.config.properties")).getFile());
                        break;
                    case "stage":
                        ip = new FileInputStream(Objects.requireNonNull(getClass().getClassLoader().getResource("config/stage.config.properties")).getFile());
                        break;
                    default:
                        throw new APIFrameworkException("Correct Environment is not provided");
                }
            }
        }catch (FileNotFoundException e){
            throw new APIFrameworkException(e.getMessage());
        }

        try {
            prop.load(ip);
        }catch(IOException e){
            throw new APIFrameworkException(e.getMessage());
        }

        return prop;
    }
/*public Properties initProp(){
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
}*/
}
