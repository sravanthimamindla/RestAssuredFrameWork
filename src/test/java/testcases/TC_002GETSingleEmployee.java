package testcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import io.restassured.RestAssured;
import io.restassured.http.Method;

public class TC_002GETSingleEmployee extends Baseclass{

	@BeforeClass
	void getEmployeeData() throws InterruptedException
	{
		logger.info("....Started single Employees.....");
		
		RestAssured.baseURI ="https://dummy.restapiexample.com/api/v1";
		httpRequest = RestAssured.given();
		response = httpRequest.request(Method.GET,"/employee/" +id);
		Thread.sleep(3000);
	}
	
	
	@Test(priority = 2)
	void checkResponseBody()
	{
		logger.info("....Checking ResponseBody.....");
		
		String responseBody =response.getBody().asString();
		logger.info("Response Body is : " +responseBody);
		
		
		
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
		logger.info("....Checking ResponseTime.....");
		
		long responseTime =response.getTime();
		logger.info("Statuscode is : " +responseTime);
		
		if(responseTime>2000)
		  logger.warn("Response time is greater than 2000");
		Assert.assertTrue(responseTime<2000);
		
	}
     
	
	
	@AfterClass
	void tearDown()
	{
		logger.info("....Finished Get All Employees");
	}
}
