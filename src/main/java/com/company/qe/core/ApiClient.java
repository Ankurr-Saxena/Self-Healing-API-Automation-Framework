
package com.company.qe.core;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    public static RequestSpecification request() {
        return RestAssured.given().header("Content-Type", "application/json");
    }
}
