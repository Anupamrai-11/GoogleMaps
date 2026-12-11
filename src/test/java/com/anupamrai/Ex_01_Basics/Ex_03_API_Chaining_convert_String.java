package com.anupamrai.Ex_01_Basics;

import files.payload;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Ex_03_API_Chaining_convert_String {

    public static void main(String[] args) {
       RestAssured.baseURI="https://rahulshettyacademy.com";
       String response= given().log().all().queryParam("key","qaclick123")
                .header("Content-type","application/json").
                body(payload.AddPlace()).when().post("maps/api/place/add/json").then()
                .extract().response().asString();

        System.out.println(response);


    }
}
