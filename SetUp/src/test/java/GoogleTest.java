
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;

public class GoogleTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }

    @Test
    public void verifyGoogleTitle() {

        driver.get("https://www.google.com");

        String actualTitle = driver.getTitle();

        String expectedTitle = "Google";

        Assert.assertEquals(actualTitle, expectedTitle);

        System.out.println("Google title verified!");

    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

    }

    @Test
    public void getUserTest() {

        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", notNullValue());
    }

    @Test
    public void createUserTest() {

        String requestBody = "{\n" +
                "  \"name\": \"Arun\",\n" +
                "  \"username\": \"arun123\",\n" +
                "  \"email\": \"arun@gmail.com\"\n" +
                "}";

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)

                .when()
                .post("https://jsonplaceholder.typicode.com/users")

                .then()
                .statusCode(201)
                .body("name", equalTo("Arun"))
                .body("username", equalTo("arun123"))
                .body("email", equalTo("arun@gmail.com"))
                .log().all();
    }

    @Test
    public void updateUserTest() {

        String requestBody = "{\n" +
                "  \"id\": 1,\n" +
                "  \"name\": \"Arun Updated\",\n" +
                "  \"username\": \"arun123\",\n" +
                "  \"email\": \"arunupdated@gmail.com\"\n" +
                "}";

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)

                .when()
                .put("https://jsonplaceholder.typicode.com/users/1")

                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Arun Updated"))
                .body("username", equalTo("arun123"))
                .body("email", equalTo("arunupdated@gmail.com"))
                .log().all();
    }

    @Test
    public void mygetTest(){
        String test = "https://jsonplaceholder.typicode.com/users/1";

        given().when().get(test).then().log().all();

    }

    public void myLauch(){

    }
}
