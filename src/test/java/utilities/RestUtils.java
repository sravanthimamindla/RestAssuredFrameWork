package utilities;

import org.apache.commons.lang3.RandomStringUtils;

public class RestUtils {

    public static String empName() {
        String generatedString = RandomStringUtils.randomAlphabetic(5);
        return "API_" + generatedString;
    }

    public static String empSal() {
        String generatedNumber = RandomStringUtils.randomNumeric(5);
        return generatedNumber;
    }

    public static String empAge() {
        String generatedNumber = RandomStringUtils.randomNumeric(2);
        return generatedNumber;
    }
}