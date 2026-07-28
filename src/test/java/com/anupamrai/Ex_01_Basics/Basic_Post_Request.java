package com.anupamrai.Ex_01_Basics;

import files.ReusableMethods;
import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Basic_Post_Request {

    public static void main(String[] args) {
       // post addplace

        RestAssured.baseURI="https://rahulshettyacademy.com";
       String response = given().log().all().queryParam("key","qaclick123").
                header("Content-Type","application/json").
    body(payload.AddPlace()).when().post("/maps/api/place/add/json").
                then().assertThat().body("scope",equalTo("APP"))
                .header("Server","Apache/2.4.52 (Ubuntu)").statusCode(200).extract().response().asString();
        System.out.println(response);

        JsonPath js = new JsonPath(response);
       String placeId =js.getString("place_id");
        System.out.println(placeId);

        // update place
          String newAddress = "90 Summer walk, USA";
        given().log().all().queryParam("key","qaclick123").
                header("Content-Type","application/json").
                body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +
                        "\"address\":\""+newAddress+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}").when().put("/maps/api/place/update/json").
                then().assertThat().statusCode(200).log().all()
                .body("msg",equalTo("Address successfully updated"));

            // get place

                 String getPlaceResponse=given().log().all().queryParam("key","qaclick123").
                   queryParam("place_id",placeId).
                   header("Content-Type","application/json").
                   when().get("/maps/api/place/get/json")
                   .then().log().all().assertThat().statusCode(200)
                   .extract().response().asString();

        JsonPath js1 =ReusableMethods.rawToJson(getPlaceResponse);
                 String actualAddress = js1.getString("address");
        System.out.println(actualAddress);

       // Another way
        Assert.assertEquals(actualAddress,newAddress);


        //negative
        Assert.assertEquals(actualAddress,"New Delhi");


    }
}
