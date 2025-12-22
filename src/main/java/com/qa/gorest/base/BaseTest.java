package com.qa.gorest.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.configuration.ConfigManager;
import java.util.Properties;

public class BaseTest {

    protected Properties prop;
    protected String baseUrl;
    protected ConfigManager config;
    protected RestClient client;

    @Parameters("baseUrl")
    @BeforeClass
    public void setUp(String baseUrl){
        RestAssured.filters(new AllureRestAssured());
        config = new ConfigManager();
        this.prop = config.initProp();
        this.baseUrl = baseUrl;
       // client = new RestClient(prop, baseUrl);

    }
}
