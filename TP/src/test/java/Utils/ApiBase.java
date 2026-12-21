package Utils;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import Utils.ConfigReader;

public class ApiBase {

public static RequestSpecification request;


public void initializeApi() {

        // Step 1: Read base URI from properties
        RestAssured.baseURI = ConfigReader.getProperty("api.base.url");

        // Step 2: Build common request specification
        request = RestAssured
                .given()
                .header(ConfigReader.getProperty("api.key"),ConfigReader.getProperty("api.value"))
                .contentType("application/json")
                .log().all();
    }



}
