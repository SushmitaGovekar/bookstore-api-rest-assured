package org.demo.tests;

import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import org.demo.TestUtils;
import org.demo.helper.ApiHelper;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {

    ApiHelper api;
    ValidatableResponse res;
    JsonPath jsonResponse;
    String email;
    String password;

    @BeforeTest
    public void setUp(){
        api = new ApiHelper();
        email= api.rb.pReader.getProperty("email");
        password = api.rb.pReader.getProperty("password");
    }

    @Test(priority = 0, description = "verify signing up with a new user")
    public void signupNewUser(){
        res = api.signup(TestUtils.getRandomEmail(), password);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertEquals(jsonResponse.getString("message"), "User created successfully", "User not created");
    }

    @Test(priority = 1, description = "verify signing up with existing user throws error")
    public void signupWithExistingUser(){
        res = api.signup(email, password);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 400);
        Assert.assertEquals(jsonResponse.getString("detail"),"Email already registered", "No message found with Email registered");
    }

    @Test(priority = 2, description = "verify login successful on by providing valid credentials")
    public void loginWithCorrectEmail(){
        res = api.login(email, password);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertNotNull(jsonResponse.getString("access_token"),"Token not generated");
        Assert.assertEquals(jsonResponse.getString("token_type"), "bearer");
    }

    @Test(priority = 3, description = "Verify login api throws error on providing incorrect email")
    public void loginWithIncorrectEmail(){
        res = api.login("test1@gmail.com", password);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 400);
        Assert.assertEquals(jsonResponse.getString("detail"),"Incorrect email or password");
    }

    @Test(priority = 4, description = "Verify login api throws error on providing incorrect password")
    public void loginWithIncorrectPassword(){
        res = api.login(email, "12345");
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 400);
        Assert.assertEquals(jsonResponse.getString("detail"),"Incorrect email or password");
    }

}
