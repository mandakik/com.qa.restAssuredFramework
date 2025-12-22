package com.qa.amadus.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.constants.APIConstants;
import com.qa.gorest.constants.APIHttpStatus;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class GetFlightDataTest extends BaseTest {

    String accessToken;
    Response response;

    @Parameters({"baseUrl","grant_type","client_id","client_secret"})
    @BeforeMethod
    public void getAccessToken(String baseUrl, String grant_type, String client_id, String client_secret){
        client = new RestClient(prop, baseUrl);
        RestClient cli = new RestClient(prop, baseUrl);
        accessToken = cli.getAccessToken(APIConstants.FLIGHT_TOKEN,grant_type, client_id, client_secret);
    }

    @Test
    public void getFlightDetails(){
        Map<String, String> authHeader = new HashMap<>();
        authHeader.put("Authorization","Bearer "+accessToken);

        Map<String, Object> queryParam = new HashMap<>();
        queryParam.put("origin","PAR");
        queryParam.put("maxPrice",200);
        response = client.get(APIConstants.GET_FLIGHT_DATA,authHeader,queryParam,true,false)
                .then().assertThat().statusCode(APIHttpStatus.OK_200.getCode()).and().extract().response();

        JsonPath js = response.jsonPath();
        String type = js.get("data[0].type");
        System.out.println(type); //flight-destination
    }
}
