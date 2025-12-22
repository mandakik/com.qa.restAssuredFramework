package com.qa.gorest.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.constants.APIConstants;
import com.qa.gorest.constants.APIHttpStatus;
import com.qa.gorest.pojo.User;
import com.qa.gorest.utils.StringUtils;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class CreateUserTest extends BaseTest {

    @BeforeMethod
    public void setUpClient(){
        client = new RestClient(prop, baseUrl);
    }

    @Test
    public void createUser(){

        User user1 = new User("Atreya", StringUtils.createRandomEmailID(),"male","Active");
        Map<String,String> headers = new HashMap<>();
        headers.put("Content-Type","application/json");
        Response response = client.post(APIConstants.GOREST_ENDPOINT,"json",user1, headers, true,true);
        response.then().log().all()
                .assertThat()
                .statusCode(APIHttpStatus.CREATED_201.getCode())
                .and()
                .body("id",is(notNullValue()));
    }
}
