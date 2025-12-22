package com.qa.gorest.utils;

public class StringUtils {

    public static String createRandomEmailID(){
        return "firstName_"+System.currentTimeMillis()+"@mail.com";
    }
}
