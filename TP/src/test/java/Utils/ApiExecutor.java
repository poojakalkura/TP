package Utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiExecutor {

public static Response executeApi(RequestSpecification request,String httpMethod, String endpoint,Object requestBody) {

        switch (httpMethod.toUpperCase()) 
        {

            case "POST":
                return request.body(requestBody.toString()).post(endpoint);

            case "PUT":
                return request.body(requestBody.toString()).put(endpoint);

            case "PATCH":
                return request.body(requestBody.toString()).patch(endpoint);

            case "GET":
                return request.get(endpoint);

            case "DELETE":
                return request.delete(endpoint);

            default:
                throw new IllegalArgumentException(
                        "Invalid HTTP Method: " + httpMethod);
        }
    }


}
