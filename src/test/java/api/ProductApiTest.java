package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ProductApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://automationexercise.com/api";
    }

    @Test(groups = {"api", "smoke"})
    public void verifyGetAllProductsReturnsList() {
        Response response = given()
                .when().get("/productsList")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "responseCode must be 200");

        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(), "Product List must not be empty");

    }

    @Test(groups = {"api", "regression"})
    public void verifyProductsListReturned405() {
        Response response = given()
                .when().post("/productsList")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 405, "ResponseCode must be 405");
        Assert.assertEquals(json.getString("message"), "This request method is not supported.",
                "Message must be equals");
    }

    @Test(groups = {"api", "smoke"})
    public void verifySearchedProductsReturned() {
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
        Assert.assertTrue(response.asString().toLowerCase().contains("top"), "Response must contain 'top'");
    }

    @Test(groups = {"api", "regression"})
    public void verifySearchProductWithoutParamReturns400() {
        Response response = given()
                .when().post("/searchProduct")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 400, "responseCode 400");
        Assert.assertEquals(json.getString("message"),
                "Bad request, search_product parameter is missing in POST request.", "Message must match");
    }

}


