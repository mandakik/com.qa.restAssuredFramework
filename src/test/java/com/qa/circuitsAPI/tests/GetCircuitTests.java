package com.qa.circuitsAPI.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GetCircuitTests extends BaseTest {

    @BeforeMethod
    public void setUpClient(){
        client = new RestClient(prop, baseUrl);
    }

    @Test
    public void getCircuitData(){
        Response response = client.get("/api/f1/2019/circuits.json",true,false);
        response.then().assertThat().statusCode(200);
    }
}
