
package baseclass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Baseclass {

    public static RequestSpecification httpRequest;
    public static Response response;

    // Logger initialization
    public static Logger logger = LogManager.getLogger(Baseclass.class);
    
    public String id= "7";

}

