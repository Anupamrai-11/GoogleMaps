package com.anupamrai.Ex_01_Basics;

import files.payload;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Basic_Post_Request {

    public static void main(String[] args) {

        RestAssured.baseURI="https://rahulshettyacademy.com";
        given().log().all().queryParam("key","qaclick123").
                header("Content-Type","application/json").
    body(payload.AddPlace()).when().post("/maps/api/place/add/json").
                then().assertThat().body("scope",equalTo("APP"))
                .header("Server","Apache/2.4.52 (Ubuntu)").statusCode(200).log().all();
    }
}
