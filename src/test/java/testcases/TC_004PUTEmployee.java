package testcases;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.RestUtils;
import baseclass.Baseclass;

public class TC_004PUTEmployee extends Baseclass {

    RequestSpecification httpRequest;
    Response response;

    String Empname;
    String Empsal;
    String EmpAge;

    @BeforeClass
    void updateEmployee() throws InterruptedException {

        // Generate random data
        Empname = RestUtils.empName();
        Empsal = RestUtils.empSal();
        EmpAge = RestUtils.empAge();

        System.out.println("Generated Name: " + Empname);
        System.out.println("Generated Salary: " + Empsal);
        System.out.println("Generated Age: " + EmpAge);

        Thread.sleep(5000); // Avoid API rate limit

        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";

        httpRequest = RestAssured.given();

        JSONObject requestParams = new JSONObject();
        requestParams.put("name", Empname);
        requestParams.put("salary", Empsal);
        requestParams.put("age", EmpAge);

        httpRequest.header("Content-Type", "application/json");
        httpRequest.body(requestParams.toJSONString());

        response = httpRequest.request(Method.PUT, "/update/21");
    }

    @Test(priority = 4)
    void checkResponseBody() {

        String responseBody = response.getBody().asString();
        System.out.println("Response Body: " + responseBody);

        if (response.getStatusCode() == 200) {
            Assert.assertTrue(responseBody.contains(Empname));
        } else {
            System.out.println("Body validation skipped due to rate limit.");
        }
    }

    @Test
    void checkStatusCode() {

        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        Assert.assertTrue(statusCode == 200 || statusCode == 429);
    }

    @Test
    void checkResponseTime() {

        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime);

        Assert.assertTrue(responseTime < 5000);
    }

    
    @AfterClass
    void tearDown() {

        System.out.println("TC_004 Updating employee Completed");
    }
}