package api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;


public class BookingApi {

        @Test
    public void apiTests()
        {
            RestAssured.baseURI = "https://restful-booker.herokuapp.com";

           String token =  given().log().all().contentType(ContentType.JSON).body("{\"username\":\"admin\",\"password\":\"password123\"}")
                    .when().post("/auth").then().log().ifValidationFails().statusCode(200).extract().path("token");

           System.out.println("Token is "+token);
        }
}
