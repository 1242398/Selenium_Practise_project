import Pages.PojoClass;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PostBodyRequest extends PojoClass {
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
    public void postBodyRequest(){
        PojoClass a = new PojoClass();
        a.setAge(19);
        a.setCity("bangalore");
        a.setUsername("putul");
        System.out.println(a.getCity());

        withApiKey(given())
                .contentType(ContentType.JSON)
                .body(a)   // 👈 passing POJO object
                .when()
                .post("https://reqres.in/api/users")
                .then()
                .statusCode(201)
                .log().all();
//RestAssured uses Jackson library internally.
//
//It:
//
//Converts POJO ➝ JSON automatically (Serialization)
//
//Sends JSON in request body
//
//You don’t need to manually convert to JSON.

    }

    public void getUser(){
        Response response= withApiKey(given())
                .when().get("https://reqres.in/api/users/2");
        // Convert JSON response to POJO
        PojoClass user= response.as(PojoClass.class);
        // Now you can access values
        System.out.println(user.getUsername());
        System.out.println(user.getCity());
        System.out.println(user.getAge());
        //RestAssured uses Jackson ObjectMapper to:
        //
        //JSON ➝ Java Object
        //This is called Deserialization

    }

    private io.restassured.specification.RequestSpecification withApiKey(
            io.restassured.specification.RequestSpecification req) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return req;
        }
        return req.header("x-api-key", apiKey);
    }

}
