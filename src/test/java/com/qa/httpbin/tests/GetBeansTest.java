package com.qa.httpbin.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GetBeansTest extends BaseTest {

    @BeforeMethod
    public void setUpClient(){
        client = new RestClient(prop, baseUrl);
    }

    @Test
    public void getBeansData(){
        Response response = client.get("/get",false,false);
        System.out.println(response.prettyPrint());
    }
}
