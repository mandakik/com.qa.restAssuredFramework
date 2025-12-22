package com.qa.gorest.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.constants.APIConstants;
import com.qa.gorest.constants.APIHttpStatus;
import com.qa.gorest.utils.JsonPathValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;

public class GetUserTest extends BaseTest {

    @BeforeMethod
    public void setUpClient(){
        client = new RestClient(prop, baseUrl);
    }

    @Test(priority = 3)
    public void getAllUsers(){
        Response response = client.get(APIConstants.GOREST_ENDPOINT,true,true);
        response.then().assertThat().statusCode(APIHttpStatus.OK_200.getCode());
        //List<Integer> userIds = response.jsonPath().getList("id");
        //JsonPath.read(response.asString(),"id");
    }

    @Test(priority = 2)
    public void getSpecificUser(){
        Response response = client.get(APIConstants.GOREST_ENDPOINT+"/"+8301752,true,true);
        response.then().assertThat().statusCode(APIHttpStatus.OK_200.getCode());
        //response.then().assertThat().body("id",equalTo(8301752));
        int id = JsonPathValidator.read(response,"id");
        Assert.assertEquals(id, 8301752);
    }

    @Test(priority = 1)
    public void getUsersWithQueryParam(){
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type","application/json");

        Map<String, Object> queries = new HashMap<>();
        queries.put("name","Mandakini");
        Response response = client.get(APIConstants.GOREST_ENDPOINT,headers,queries,true, true);
        response.then().assertThat().statusCode(APIHttpStatus.OK_200.getCode());
    }
}
