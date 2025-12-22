package com.qa.gorest.utils;
import com.jayway.jsonpath.JsonPath;

import com.qa.gorest.frameworkExceptions.APIFrameworkException;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

public class JsonPathValidator {

    public static <T> T read(Response response, String path){
        try {
            return JsonPath.read(response.getBody().asString(), path);
        } catch (Exception e) {
            throw new APIFrameworkException(e.getMessage());
        }
    }

    public static <T> List<T> readList(Response response, String path){
        try {
            return JsonPath.read(response.getBody().asString(), path);
        } catch (Exception e) {
            throw new APIFrameworkException(e.getMessage());
        }
    }

    public static <T> List<Map<String, T>> readListOfMaps(Response response, String path){
        try {
            return JsonPath.read(response.getBody().asString(), path);
        } catch (Exception e) {
            throw new APIFrameworkException(e.getMessage());
        }
    }

}
