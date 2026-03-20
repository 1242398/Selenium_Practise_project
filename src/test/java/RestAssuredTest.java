import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class RestAssuredTest {
    private String apiKey;

    @BeforeClass
    public void relaxHttpsValidation() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    @BeforeClass
    public void loadApiKey() {
        apiKey = System.getenv("REQRES_API_KEY");
        if (apiKey == null || apiKey.trim().isEmpty()) {
            apiKey = System.getProperty("reqres.api.key");
        }
        if (apiKey == null || apiKey.trim().isEmpty()) {
            apiKey = null;
            System.out.println("REQRES_API_KEY not set; sending requests without x-api-key");
        }
    }

    @Test
    public void getUser() {
        RestAssured.baseURI = "https://reqres.in";

       Response response= withApiKey(given())
                .contentType(ContentType.JSON)
                .when()
                .get("/api/users/2");
//                .then()
//                .statusCode(200)
//                .body("data.id", equalTo(2))
//                .body("data.email", notNullValue());
        System.out.println(response.asPrettyString());
        System.out.println("The body is:"+response.getBody().asPrettyString());
  //String body= response.jsonPath().
    }

    @Test
    public void getUser1() {


        RestAssured.baseURI="https://reqres.in";

        withApiKey(given())
                .when()
                .get("/api/users/2")
                .then()
                .statusCode(200)
                .body("data.id",equalTo(2))
                .body("data.first_name",equalTo("Janet"));

    }

    @Test
    public void patchUser(){

        RestAssured.baseURI= "https://reqres.in";
        String requestBody= "{\n" +
                "  \"first_name\": \"putul\",\n" +
                "  \"last_name\": \"pal\"\n" +
                "}";
        Response response= withApiKey(given()).
                contentType("application/json").
                body(requestBody).
                when().
                patch("/api/users/2");

        //response.then().statusCode(200).body("first_name",equalTo("putul"));

  System.out.println("The  update:" +response.asPrettyString());
    }

    @Test
    public void postRequest()
    {
        RestAssured.baseURI="https://reqres.in";
        String requestBody= "{\n" +
                "  \"first_name\": \"putul\",\n" +
                "  \"last_name\": \"pal\"\n" +
                "}";
         withApiKey(given()).
                contentType("application/json").
                body(requestBody).post("/api/users").then().statusCode(201);

    }

    private io.restassured.specification.RequestSpecification withApiKey(
            io.restassured.specification.RequestSpecification req) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return req;
        }
        return req.header("x-api-key", apiKey);
    }
}
