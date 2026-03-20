import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PracticePayloadTest {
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
    public void postUser() {
//     {
//        "id": 1,
//        "name": "putul",
//        "city": ["bangalore", "Chennai"]
//        }

        Map<String,Object> map= new LinkedHashMap<>();
        map.put("id",1);
        map.put("name","putul");
        List<String> cities= new LinkedList<>();
        cities.add("bangalore");
        cities.add("Chennai");
        map.put("city",cities);
        RestAssured.baseURI= "https://reqres.in";
        withApiKey(given()).
                          body(map).when().post("/api/users").then().statusCode(201).body("name",hasItem("putul"));
//        int id= response.jsonPath().getInt("id");
//        List<String> citiesName= response.jsonPath().getList("city");
//        Assert.assertEquals(citiesName.get(0),"bangalore");



    }

    private io.restassured.specification.RequestSpecification withApiKey(
            io.restassured.specification.RequestSpecification req) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return req;
        }
        return req.header("x-api-key", apiKey);
    }

}
