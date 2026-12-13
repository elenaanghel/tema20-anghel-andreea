package com.hapifyme.stepsdefinitions;

import com.hapifyme.api.models.RegisterRequest;
import com.hapifyme.api.utils.ConfigManager;
import com.hapifyme.api.utils.DataGenerator;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.restassured.response.Response;

import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class RegisterSteps {

    private final String baseUrl = ConfigManager.getBaseUrl();

    private String email;
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    private String apiKey;
    private int userId;

    private Response registerResponse;

    @Given("I have valid registration details")
    public void iHaveValidRegistrationDetails() {

        email = DataGenerator.generateEmail();
        username = DataGenerator.generateUsername();
        password = DataGenerator.generatePassword();
        firstName = DataGenerator.generateName();
        lastName = DataGenerator.generateName();
    }

    @When("I register a new HapifyMe user")
    public void iRegisterANewHapifyMeUser() {

        RegisterRequest registerRequest = new RegisterRequest(
                username,
                email,
                password,
                firstName,
                lastName
        );

        registerResponse = given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .body(registerRequest)
                .when()
                .post("/user/register.php");

        System.out.println("REGISTER RESPONSE: " + registerResponse.asString());
    }

    @Then("the user should be successfully registered")
    public void theUserShouldBeSuccessfullyRegistered() {

        registerResponse.then().statusCode(201);

        username = registerResponse.jsonPath().getString("username");

        Assert.assertNotNull(username, "Username was not returned!");
    }

    @Then("I should receive a valid API key and user ID")
    public void iShouldReceiveAValidApiKeyAndUserId() {

        apiKey = registerResponse.jsonPath().getString("api_key");
        userId = registerResponse.jsonPath().getInt("user_id");

        Assert.assertNotNull(apiKey, "API Key was not returned!");
        Assert.assertTrue(userId > 0, "Invalid User ID!");

        System.out.println("Registered Username: " + username);
        System.out.println("API Key received!");
        System.out.println("User ID: " + userId);
    }
}
