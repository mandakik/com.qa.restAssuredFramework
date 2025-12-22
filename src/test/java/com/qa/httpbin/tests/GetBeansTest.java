package com.qa.httpbin.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.constants.APIConstants;
import com.qa.gorest.constants.APIHttpStatus;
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
        Response response = client.get(APIConstants.GET_BIN_ENDPOINT,false,false);
        response.then().assertThat().statusCode(APIHttpStatus.OK_200.getCode());
        System.out.println(response.prettyPrint());
    }
}
