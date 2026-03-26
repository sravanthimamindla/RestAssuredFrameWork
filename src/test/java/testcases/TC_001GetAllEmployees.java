package testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import io.restassured.RestAssured;
import io.restassured.http.Method;

public class TC_001GetAllEmployees extends Baseclass {

    @BeforeClass
    void getAllEmployees() throws InterruptedException {

        logger.info("....Started GetAllEmployees.....");

        RestAssured.baseURI ="https://dummy.restapiexample.com/api/v1";

        httpRequest = RestAssured.given();

        response = httpRequest.request(Method.GET,"/employees");

        Thread.sleep(3000);
    }

    @Test(priority = 1)
    void checkResponseBody() {

        logger.info("....Checking ResponseBody.....");

        String responseBody = response.getBody().asString();

        logger.info("Response Body is : " + responseBody);

        
    }

    @Test
    void checkStatusCode() {

        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        Assert.assertTrue(statusCode == 200 || statusCode == 429);
    }

    @Test(priority = 3)
    void checkResponseTime() {

        logger.info("....Checking ResponseTime.....");

        long responseTime = response.getTime();

        logger.info("Response Time is : " + responseTime);

        if(responseTime > 5000)
            logger.warn("Response time is greater than expected");

        Assert.assertTrue(responseTime < 10000);
    }

    @AfterClass
    void tearDown() {

        logger.info("....Finished GetAllEmployees Test.....");

    }
}