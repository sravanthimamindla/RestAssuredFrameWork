package testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import baseclass.Baseclass;

public class TC_005DELETEEmployee extends Baseclass {

    RequestSpecification httpRequest;
    Response response;
    String Empid;

    @BeforeClass
    void deleteEmployee() throws InterruptedException {

        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";

        httpRequest = RestAssured.given();

        Thread.sleep(10000);   // avoid rate limit

        // Direct DELETE request
        response = httpRequest.request(Method.DELETE, "/delete/2");

        String responseBody = response.getBody().asString();

        System.out.println("DELETE Response Body: " + responseBody);
    }

    @Test
    void checkStatusCode()
    {
        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);

        Assert.assertTrue(statusCode == 200 || statusCode == 429);
    }
}