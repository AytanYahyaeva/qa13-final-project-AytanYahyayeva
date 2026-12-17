package api;

import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductApiTest {
    private String email;
    private final String password = "password55";
    Map<String, String> user = new HashMap<>();
    @BeforeClass
    public void setUp(){
        RestAssured.baseURI = "https://automationexercise.com/api";
        email = "user" + System.currentTimeMillis() + "@test.com";
    }
    @Test(groups = {"api","smoke"})
    public void verifyGetAllProducts(){
       Response response = given()
                .when().get("/productsList")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "responseCode 200 olmalıdır");

        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(), "Product List must not be empty");

    }

    @Test(groups = {"api","smoke"})
    public void verifyMethodisnotAllowed(){
        Response response = given()
                .when().post("/productsList")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),405,"ResponseCode must be 405");
        Assert.assertEquals(json.getString("message"), "This request method is not supported.",
                "Message must be equals");
    }

    @Test(groups = {"api","smoke"})
    public void verifySearchedProductsisreturned(){
        Response response = given()
                .formParam("search_product", "top")
                .when().post("/searchProduct")
                .then()
                .statusCode(200)
                .extract().response();
        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "responseCode must be 200");
        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(), "Searched list must be not empty");
    }
    @Test(groups = {"api", "smoke"})
    public void verifySearchProductWithoutParamReturns400() {
        Response response = given()
                .when().post("/searchProduct")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 400, "responseCode 400");
        Assert.assertEquals(json.getString("message"),
                "Bad request, search_product parameter is missing in POST request.");
    }


    }


