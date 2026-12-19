package api;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;
public class AccountApiTest {

    private final Map<String, String> user = new HashMap<>();
    private String email;
    private final String password = "Test12345";

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        email = "user" + System.currentTimeMillis() + "@test.com";
    }
    @Test(groups = {"api", "smoke"})
    public void verifyCreateAccount() {

        user.put("name", "Aytan");
        user.put("email", email);
        user.put("password", password);
        user.put("title", "Mrs");
        user.put("birth_date", "06");
        user.put("birth_month", "April");
        user.put("birth_year", "2004");
        user.put("firstname", "Aytan");
        user.put("lastname", "Yahyayeva");
        user.put("company", "Unibank");
        user.put("address1", "Street_1");
        user.put("address2", "Street_2");
        user.put("country", "Azerbaijan");
        user.put("zipcode", "5005");
        user.put("state", "State");
        user.put("city", "Sumgait");
        user.put("mobile_number", "0555555555");

        Response response = given()
                .formParams(user)
                .when().post("/createAccount")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 201, "responseCode must be 201");
        Assert.assertEquals(json.getString("message"), "User created!", "Message must be-User created");
    }

    @Test(groups = {"api", "smoke"}, dependsOnMethods = "verifyCreateAccount")
    public void verifyLoginWithValidCredentials() {
        Response response = given()
                .formParam("email", email)
                .formParam("password", password)
                .when().post("/verifyLogin")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "ResponseCode must be 200");
        Assert.assertEquals(json.getString("message"), "User exists!", "Message must be-User exists");

    }

    @Test(groups = {"api", "regression"}, dependsOnMethods = "verifyLoginWithValidCredentials")
    public void verifyUpdateAccount() {
        user.put("city", "Baku");
        Response response = given()
                .formParams(user)
                .when().put("/updateAccount")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "responseCode must be 200");
        Assert.assertEquals(json.getString("message"), "User updated!", "Message must be correct");
    }
    @Test(groups = {"api", "smoke"}, dependsOnMethods = "verifyUpdateAccount")
    public void verifyDeleteExistAccount() {
        Response response = given()
                .formParam("email", email)
                .formParam("password", password)
                .when().delete("/deleteAccount")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 200, "ResponseCode must be 200");
        Assert.assertEquals(json.getString("message"), "Account deleted!", "Message must be-Account deleted!");
    }

    @Test(groups = {"api", "regression"})
    public void verifyLoginWithInvalidCredentialsReturns404() {
        Response response = given()
                .formParam("email", "wrong@test.com")
                .formParam("password", "wrongPassword")
                .when().post("/verifyLogin")
                .then()
                .statusCode(200)
                .extract().response();

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(json.getInt("responseCode"), 404, "responseCode must be 404");
        Assert.assertEquals(json.getString("message"), "User not found!", "Message must match");
    }
}
