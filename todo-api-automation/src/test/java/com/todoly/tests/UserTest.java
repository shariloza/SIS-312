package com.todoly.tests;

import com.todoly.base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserTest extends BaseTest {

    static int userId;

    static String email = "shari" + System.currentTimeMillis() + "@mail.com";
    static String password = "123456";

    @BeforeEach
    void setupTest() {
        System.out.println("Iniciando prueba - Shari Loza");
    }

    @AfterEach
    void teardownTest() {
        System.out.println("Finalizando prueba - Shari Loza");
    }

    @Test
    @Order(1)
    @Description("Create user")
    @Owner("Shari Loza")
    public void createUserTest() {

        String body = """
                {
                    "Email": "%s",
                    "FullName": "Shari Loza",
                    "Password": "%s"
                }
                """.formatted(email, password);

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(body)
                .when()
                        .post("/api/user.json")
                .then()
                        .statusCode(200)
                        .body("FullName", equalTo("Shari Loza"))
                        .extract().response();

        userId = response.jsonPath().getInt("Id");

        System.out.println("USER ID: " + userId);
    }

    @Test
    @Order(2)
    @Description("Get user")
    public void getUserTest() {

        given()
                .auth()
                .preemptive()
                .basic(email, password)

        .when()
                .get("/api/user.json")

        .then()
                .statusCode(200)
                .body("Email", equalTo(email));
    }

    @Test
    @Order(3)
    @Description("Update user")
    public void updateUserTest() {

        String body = """
                {
                    "FullName": "Shari Loza Actualizado"
                }
                """;

        given()
                .auth()
                .preemptive()
                .basic(email, password)
                .contentType(ContentType.JSON)
                .body(body)

        .when()
                .put("/api/user/" + userId + ".json")

        .then()
                .statusCode(200)
                .body("FullName", equalTo("Shari Loza Actualizado"));
    }

    @Test
    @Order(4)
    @Description("Delete user")
    public void deleteUserTest() {

        given()
                .auth()
                .preemptive()
                .basic(email, password)

        .when()
                .delete("/api/user/" + userId + ".json")

        .then()
                .statusCode(200);
    }
}
