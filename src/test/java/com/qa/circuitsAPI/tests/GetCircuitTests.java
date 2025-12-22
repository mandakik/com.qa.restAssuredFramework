package com.qa.circuitsAPI.tests;

import com.qa.gorest.base.BaseTest;
import com.qa.gorest.client.RestClient;
import com.qa.gorest.constants.APIConstants;
import com.qa.gorest.constants.APIHttpStatus;
import com.qa.gorest.utils.JsonPathValidator;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class GetCircuitTests extends BaseTest {

    @BeforeMethod
    public void setUpClient(){
        client = new RestClient(prop, baseUrl);
    }

    @Test
    public void getCircuitData(){
        Response response = client.get(APIConstants.CIRCUIT_ENDPOINT +"/2019/circuits.json",true,false);
        response.then().assertThat().statusCode(APIHttpStatus.OK_200.getCode());
    }

    @Test
    public void getCountryValue(){
        Response response = client.get(APIConstants.CIRCUIT_ENDPOINT+"/2016/circuits.json",true,false);

        List<String> countries = JsonPathValidator.readList(response,"$.MRData.CircuitTable.Circuits[?(@.circuitId == 'shanghai')].Location.country");
        System.out.println(countries);
    }
}
