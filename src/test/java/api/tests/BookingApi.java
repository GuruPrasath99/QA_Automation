package api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;


public class BookingApi {

        @Test
    public void apiTests()
        {
//            RestAssured.baseURI = "https://restful-booker.herokuapp.com";
//
//           String token =  given().log().all().contentType(ContentType.JSON).body("{\"username\":\"admin\",\"password\":\"password123\"}")
//                    .when().post("/auth").then().log().ifValidationFails().statusCode(200).extract().path("token");
//
//           System.out.println("Token is "+token);
            String api = RestAssured.given()
                    .auth().preemptive().basic("guruprasath30121999", "VC8GF0EB5G7n5qxdlSLHAotENhc2rjdCI3lO2MRusjHiufdgJM")
                    .multiPart("appFile", new File("C:\\Users\\Guru Prasath\\Downloads\\mda-androidTest-2.3.0-27.apk"))
                    .multiPart("name", "mydemoapp")
                    .when()
                    .post("https://manual-api.lambdatest.com/app/upload/realDevice")
                    .then()
                    .statusCode(200)
                    .extract().path("app_url");

            System.out.println(api);
        }
}
