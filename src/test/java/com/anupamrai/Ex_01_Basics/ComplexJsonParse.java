package com.anupamrai.Ex_01_Basics;

import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

    public static void main(String[] args) {
        JsonPath js = new JsonPath(payload.coursePrice());

        //Print No of courses returned by API

      int course=  js.getInt("courses.size()");
        System.out.println(course);



        //Print Purchase Amount

      int purchaseAmount=  js.getInt("dashboard.purchaseAmount");
        System.out.println(purchaseAmount);

        //Print Title of the first course

        String titleSecondCourse = js.getString("courses[1].title");
        System.out.println(titleSecondCourse);
        System.out.println("---------------------------------------------");
        //Print All course titles and their respective Prices

        for (int i=0;i<course;i++)
        {
            String coursesTitle = js.getString("courses[" + i + "].title");
            System.out.println(js.get("courses["+i+"].price").toString());
            System.out.println(coursesTitle);




        }



    }
}
