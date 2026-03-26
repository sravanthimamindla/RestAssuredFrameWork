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
public class TC_003POSTEmployee extends Baseclass {

    RequestSpecification httpRequest;
    Response response;

    String Empname = RestUtils.empName();
    String Empsal = RestUtils.empSal();
    String EmpAge = RestUtils.empAge();

    @BeforeClass
    void createEmployee() throws InterruptedException
    {
        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";

        httpRequest = RestAssured.given();

        JSONObject requestparams = new JSONObject();
        requestparams.put("name", Empname);
        requestparams.put("salary", Empsal);
        requestparams.put("age", EmpAge);

        httpRequest.header("Content-Type", "application/json");

        httpRequest.body(requestparams.toJSONString());

        response = httpRequest.request(Method.POST, "/create");

        Thread.sleep(5000);

        System.out.println("Request Sent...");
    }

    @Test(priority = 3)
    void checkResponseBody()
    {
        String responseBody = response.getBody().asString();
        System.out.println("Response Body: " + responseBody);

        
        ;
    }

    @Test
    void checkStatusCode() {

        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        Assert.assertTrue(statusCode == 200 || statusCode == 429);
    }

    @Test
    void checkResponseTime()
    {
        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime);
    }

    
    @AfterClass
    void tearDown()
    {
        System.out.println("TC_003 creating employee Completed");
    }
}