import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.module.jsv.JsonSchemaValidator;

import java.io.File;

public class GetallEmp {
    @Test(priority = 1)
    public void getemp(){
        given()
                .baseUri("https://api.restful-api.dev/")
                .when().get("/objects")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchema(new File("src/test/java/data/data.json")))
                .statusCode(200)
                .log().all();


    }
    @Test(priority = 2)
    public void createmp(){
//        Object JsonSchemaValidator;
        given()
                .baseUri("https://api.restful-api.dev/")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "        \"id\": \"30\",\n" +
                        "        \"name\": \"Application\",\n" +
                        "        \"data\": {\n" +
                        "            \"year\": 2220,\n" +
                        "            \"price\": 22220.67,\n" +
                        "            \"CPU model\": \"Intel pro Core 60\",\n" +
                        "            \"Hard disk size\": \"2 TB\"\n" +
                        "        }\n" +
                        "    }")
                .when()
                .post("/objects")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchema(new File("src/test/java/data/data.json")))

                .log().all();
    }
    @Test(enabled = false)
    public void updateEmp(){
        given()
                .baseUri("https://api.restful-api.dev/")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "        \"id\": \"77\",\n" +
                        "        \"name\": \"Apple mango orange\",\n" +
                        "        \"data\": {\n" +
                        "            \"year\": 2222,\n" +
                        "            \"price\": 4444.88,\n" +
                        "            \"CPU model\": \"Intel vore i7\",\n" +
                        "            \"Hard disk size\": \"4 TB\"\n" +
                        "        }\n" +
                        "    }")
                .when()
                .put("/objects/ff8081819782e69e019aee28dc1108a2")
                .prettyPrint();
    }
    @Test(enabled = false)
    public void deleteemp(){
        given()
                .baseUri("https://api.restful-api.dev/")
                .header("Content-Type","application/json")
                .when()
                .delete("/objects/ff8081819782e69e019aee28dc1108a2")
                .then()
                .statusCode(200);
    }
    @Test(enabled = false)
    public void createjsonFile(){

        File jsonFile=new File("data.json");
        given()
                .baseUri("https://api.restful-api.dev/")
                .header("Content-Type","application/json")
                .body(jsonFile)
                .when()
                .post("/objects")
                .prettyPrint();

    }
}
