package com.qa.gorest.client;

import com.qa.gorest.constants.APIHttpStatus;
import com.qa.gorest.frameworkExceptions.APIFrameworkException;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.Properties;

public class RestClient {

    //private static final String BASEURI="https://gorest.co.in";
    //private static final String tokenID = "507d4c7bcd56f7c675e03a63f7c58d2db935f7639a770544b4aa859110b24417";
    private static RequestSpecBuilder reqSpecBuilder;
    Properties prop;
    String BASEURI;
    String access_token;

    public RestClient(Properties prop, String BaseURI){
        reqSpecBuilder = new RequestSpecBuilder();
        this.prop = prop;
        this.BASEURI = BaseURI;
    }

    private void addAuthorizationHeader(){
        reqSpecBuilder.addHeader("Authorization","Bearer "+prop.getProperty("tokenID"));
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

    public String getAccessToken(String serviceUrl, String grant_type, String client_id, String client_secret){
        RestAssured.baseURI="https://test.api.amadeus.com";
        access_token = RestAssured.given()
                .contentType(ContentType.URLENC)
                .formParam("grant_type",grant_type)
                .formParam("client_id", client_id)
                .formParam("client_secret", client_secret)
                .when()
                .post(serviceUrl)
                .then().assertThat().statusCode(APIHttpStatus.OK_200.getCode()).and().extract().path("access_token");
        return access_token;
    }

    private RequestSpecification createRequestSpec(boolean authRequired){
        reqSpecBuilder.setBaseUri(BASEURI);
        if(authRequired) {
            addAuthorizationHeader();
        }
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Map<String,String> header,boolean authRequired){
        reqSpecBuilder.setBaseUri(BASEURI);
        if(authRequired) {
            addAuthorizationHeader();
        }
        if(header!=null){
            reqSpecBuilder.addHeaders(header);
        }
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Map<String,String> header, Map<String,Object> queryParams,boolean authRequired){
        reqSpecBuilder.setBaseUri(BASEURI);
        if(authRequired) {
            addAuthorizationHeader();
        }
        if(header!=null){
            reqSpecBuilder.addHeaders(header);
        }
        if(queryParams!=null){
            reqSpecBuilder.addQueryParams(queryParams);
        }
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Object obj, String contentType,boolean authRequired){
        reqSpecBuilder.setBaseUri(BASEURI);
        if(authRequired) {
            addAuthorizationHeader();
        }
        reqSpecBuilder.setBody(obj);
        addContentType(contentType);
        return reqSpecBuilder.build();
    }

    private RequestSpecification createRequestSpec(Object obj, String contentType, Map<String, String> headers,boolean authRequired){
        reqSpecBuilder.setBaseUri(BASEURI);
        if(authRequired) {
            addAuthorizationHeader();
        }
        if(headers!=null) {
            reqSpecBuilder.addHeaders(headers);
        }
        reqSpecBuilder.setBody(obj);
        addContentType(contentType);
        return reqSpecBuilder.build();
    }

    //*********** HTTP Methods *****************


    //*********** GET Methods *****************

    public Response get(String serviceUrl, boolean log,boolean authRequired){
        if(log) {
            return RestAssured.given().spec(createRequestSpec(authRequired)).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            return RestAssured.given().spec(createRequestSpec(authRequired))
                    .when()
                    .get(serviceUrl);
        }
    }

    public Response get(String serviceUrl, Map<String, String> headers, boolean log,boolean authRequired){
        if(log) {
            return RestAssured.given().spec(createRequestSpec(headers,authRequired)).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            return RestAssured.given().spec(createRequestSpec(authRequired))
                    .when()
                    .get(serviceUrl);
        }
    }

    public Response get(String serviceUrl, Map<String, String> headers, Map<String, Object> queryParam, boolean log,boolean authRequired){
        if(log) {
            return RestAssured.given().spec(createRequestSpec(headers,queryParam,authRequired)).log().all()
                    .when()
                    .get(serviceUrl)
                    .then().log().all()
                    .extract().response();
        }else{
            return RestAssured.given().spec(createRequestSpec(authRequired))
                    .when()
                    .get(serviceUrl);
        }
    }

    //*********** POST Methods *****************

    public Response post(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired)).log().all()
                    .when()
                    .post(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired))
                    .when()
                    .post(serviceURL);
        }
    }

    public Response post(String serviceURL, String contentType, Object requestBody, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired)).log().all()
                    .when()
                    .post(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired))
                    .when()
                    .post(serviceURL);
        }
    }


    //*********** PUT Methods *****************

    public Response put(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired)).log().all()
                    .when()
                    .put(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired))
                    .when()
                    .put(serviceURL);
        }
    }

    public Response put(String serviceURL, String contentType, Object requestBody, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired)).log().all()
                    .when()
                    .put(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired))
                    .when()
                    .put(serviceURL);
        }
    }

    //*********** PATCH Methods *****************

    public Response patch(String serviceURL, String contentType, Object requestBody, Map<String,String> headers, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired)).log().all()
                    .when()
                    .patch(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,headers,authRequired))
                    .when()
                    .patch(serviceURL);
        }
    }

    public Response patch(String serviceURL, String contentType, Object requestBody, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired)).log().all()
                    .when()
                    .patch(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(requestBody,contentType,authRequired))
                    .when()
                    .patch(serviceURL);
        }
    }

    //*********** DELETE Methods *****************

    public Response delete(String serviceURL, boolean log,boolean authRequired){
        if(log){
            return RestAssured.given(createRequestSpec(authRequired)).log().all()
                    .when()
                    .delete(serviceURL);
        }else{
            return RestAssured.given(createRequestSpec(authRequired))
                    .when()
                    .delete(serviceURL);
        }
    }
}
