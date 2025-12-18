package com.qa.gorest.client;

import com.qa.gorest.frameworkExceptions.APIFrameworkException;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class RestClient {

    private static final String BASEURI="https://gorest.co.in";
    private static final String tokenID = "507d4c7bcd56f7c675e03a63f7c58d2db935f7639a770544b4aa859110b24417";
    private static RequestSpecBuilder reqSpecBuilder;

    static{
        reqSpecBuilder = new RequestSpecBuilder();
    }

    private void addAuthorizationHeader(){
        reqSpecBuilder.addHeader("Authorization","Bearer "+tokenID);
    }

    private void addContentType(String contentType){
        switch(contentType.toLowerCase()){
            case "json":
                reqSpecBuilder.setContentType(ContentType.JSON);
                break;
            case "xml":
                reqSpecBuilder.setContentType(ContentType.XML);
                break;
            case "text":
                reqSpecBuilder.setContentType(ContentType.TEXT);
                break;
            case "multipart":
                reqSpecBuilder.setContentType(ContentType.MULTIPART);
                break;
            default:
                System.out.println("please pass correct content Type");
                throw new APIFrameworkException("INVALID CONTENT TYPE");
        }
    }

    private RequestSpecification createRequestSpec(){
        reqSpecBuilder.setBaseUri(BASEURI);
        addAuthorizationHeader();
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Map<String,String> header){
        reqSpecBuilder.setBaseUri(BASEURI);
        addAuthorizationHeader();
        if(header!=null){
            reqSpecBuilder.addHeaders(header);
        }
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Map<String,String> header, Map<String,String> queryParams){
        reqSpecBuilder.setBaseUri(BASEURI);
        addAuthorizationHeader();
        if(header!=null){
            reqSpecBuilder.addHeaders(header);
        }
        if(queryParams!=null){
            reqSpecBuilder.addQueryParams(queryParams);
        }
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Object obj, String contentType){
        reqSpecBuilder.setBaseUri(BASEURI);
        addAuthorizationHeader();
        reqSpecBuilder.setBody(obj);
        addContentType(contentType);
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Object obj, String contentType, Map<String, String> headers){
        reqSpecBuilder.setBaseUri(BASEURI);
        addAuthorizationHeader();
        if(headers!=null) {
            reqSpecBuilder.addHeaders(headers);
        }
        reqSpecBuilder.setBody(obj);
        addContentType(contentType);
        return reqSpecBuilder.build();
    }

    //*********** HTTP Methods *****************


    //*********** GET Methods *****************

    public void get(String serviceUrl, boolean log){
        if(log) {
            RestAssured.given().spec(createRequestSpec()).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            RestAssured.given().spec(createRequestSpec())
                    .when()
                    .get(serviceUrl);
        }
    }

    public void get(String serviceUrl, Map<String, String> headers, boolean log){
        if(log) {
            RestAssured.given().spec(createRequestSpec(headers)).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            RestAssured.given().spec(createRequestSpec())
                    .when()
                    .get(serviceUrl);
        }
    }

    public void get(String serviceUrl, Map<String, String> headers, Map<String, String> queryParam, boolean log){
        if(log) {
            RestAssured.given().spec(createRequestSpec(headers,queryParam)).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            RestAssured.given().spec(createRequestSpec())
                    .when()
                    .get(serviceUrl);
        }
    }

    //*********** POST Methods *****************

    public void post(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType,headers)).log().all()
                    .when()
                    .post(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType,headers))
                    .when()
                    .post(serviceURL);
        }
    }

    public void post(String serviceURL, String contentType, Object requestBody, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType)).log().all()
                    .when()
                    .post(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType))
                    .when()
                    .post(serviceURL);
        }
    }


    //*********** PUT Methods *****************

    public void put(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType,headers)).log().all()
                    .when()
                    .put(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType,headers))
                    .when()
                    .put(serviceURL);
        }
    }

    public void put(String serviceURL, String contentType, Object requestBody, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType)).log().all()
                    .when()
                    .put(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType))
                    .when()
                    .put(serviceURL);
        }
    }

    //*********** PATCH Methods *****************

    public void patch(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType,headers)).log().all()
                    .when()
                    .patch(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType,headers))
                    .when()
                    .patch(serviceURL);
        }
    }

    public void patch(String serviceURL, String contentType, Object requestBody, boolean log){
        if(log){
            RestAssured.given(createRequestSpec(requestBody,contentType)).log().all()
                    .when()
                    .patch(serviceURL);
        }else{
            RestAssured.given(createRequestSpec(requestBody,contentType))
                    .when()
                    .patch(serviceURL);
        }
    }

    //*********** DELETE Methods *****************

    public void delete(String serviceURL, boolean log){
        if(log){
            RestAssured.given(createRequestSpec()).log().all()
                    .when()
                    .patch(serviceURL);
        }else{
            RestAssured.given(createRequestSpec())
                    .when()
                    .patch(serviceURL);
        }
    }
}
