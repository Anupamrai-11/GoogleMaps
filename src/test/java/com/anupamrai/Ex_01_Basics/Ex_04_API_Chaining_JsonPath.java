package com.anupamrai.Ex_01_Basics;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class Ex_04_API_Chaining_JsonPath {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String response=given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(payload.AddPlace()).when().post("maps/api/place/add/json")
                .then().extract().response().asString();

        System.out.println(response);

        JsonPath js=new JsonPath(response);
        String placeid=js.getString("place_id");

        System.out.println(placeid);



    }
}
