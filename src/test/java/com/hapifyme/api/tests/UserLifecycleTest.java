package com.hapifyme.api.tests;

import com.hapifyme.api.models.RegisterRequest;
import com.hapifyme.api.models.LoginRequest;
import com.hapifyme.api.utils.ConfigManager;
import com.hapifyme.api.utils.DataGenerator;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserLifecycleTest {

    private final String baseUrl = ConfigManager.getBaseUrl();

    private String email;
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    private String apiKey;
    private String bearerToken;

    private int userId;

    @Test
    public void userLifecycleE2ETest() {

        email = DataGenerator.generateEmail();
        username = DataGenerator.generateUsername();
        password = DataGenerator.generatePassword();
        firstName = DataGenerator.generateName();
        lastName = DataGenerator.generateName();

        RegisterRequest registerRequest = new RegisterRequest(username, email, password, firstName, lastName);

        Response registerResponse = given().baseUri(baseUrl).contentType("application/json").body(registerRequest).when().post("/user/register.php");

        System.out.println("REGISTER RESPONSE: " + registerResponse.asString());

        registerResponse.then().statusCode(201);

        username = registerResponse.jsonPath().getString("username");

        apiKey = registerResponse.jsonPath().getString("api_key");

        userId = registerResponse.jsonPath().getInt("user_id");

        Assert.assertNotNull(username, "Username was not returned by register!");

        Assert.assertNotNull(apiKey);

        Assert.assertTrue(userId > 0);

        System.out.println("Username from Register: " + username);

        LoginRequest loginRequest = new LoginRequest(username, password);

        Response loginResponse = given().baseUri(baseUrl).contentType("application/json").body(loginRequest).when().post("/user/login.php");

        System.out.println("LOGIN RESPONSE: " + loginResponse.asString());

        loginResponse.then().statusCode(200);

        bearerToken = loginResponse.jsonPath().getString("token");

        Assert.assertNotNull(bearerToken);
        Assert.assertFalse(bearerToken.isEmpty());

        System.out.println("Login successful!");
        System.out.println("JWT Token received!");

        Response profileResponse = given().baseUri(baseUrl).header("Authorization", apiKey).queryParam("user_id", userId).when().get("/user/get_profile.php");

        System.out.println("GET PROFILE STATUS: " + profileResponse.statusCode());

        System.out.println("GET PROFILE RESPONSE: " + profileResponse.asString());

        profileResponse.then().statusCode(200);

        Response deleteResponse = given().baseUri(baseUrl).header("Authorization", "Bearer " + bearerToken).when().delete("/user/delete_profile.php");

        System.out.println("DELETE PROFILE STATUS: " + deleteResponse.statusCode());

        System.out.println("DELETE PROFILE RESPONSE: " + deleteResponse.asString());

        deleteResponse.then().statusCode(200);

    }
}
