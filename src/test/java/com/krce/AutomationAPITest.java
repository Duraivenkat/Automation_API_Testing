package com.krce;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.containsString;

public class AutomationAPITest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://automationexercise.com/api";
    }

    @Test(priority = 1)
    public void testCase01() {

        RestAssured.given()
                .when()
                .get("/productsList")
                .then()
                .log().all()
                .statusCode(200)
                .body("products.size()", Matchers.greaterThan(0));
    }
    @Test(priority = 2)
    public void testCase02() {

        RestAssured.given()
                .when()
                .post("/productsList")
                .then()
                .log().all()
                .statusCode(405)
//                .body("responseCode",Matchers.equalTo(405))
                .body(containsString("This request method is not supported."));
    }

    @Test(priority = 3)
    public void testCase03() {

        Response resp=RestAssured.given()
                .when()
                .get("/brandsList");
        resp                .then()
                .log().all()
                .statusCode(200);
        List<String> items = resp.jsonPath().getList("brands.brand");
        for(String a:items)
        {
            System.out.println(a);
        }
    }
    @Test(priority = 4)
    public void testCase04() {

        Response resp=RestAssured.given()
                .when()
                .put("/brandsList");
        String str=resp.getBody().toString();
        resp.then()
                .log().all();
        Assert.assertTrue(
                str.contains("\"responseCode\": 405"));

        Assert.assertTrue(
                str.contains("This request method is not supported."));

    }
    @Test(priority = 5)
    public void testCase05()
    {
        String product = "tshirt";

        Map<String, Object> data = Map.of(
                "search_product", product
        );

        Response resp = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .post("/search_product");

        resp
                .then()
                .log().all()
                .statusCode(404);
    }

}
