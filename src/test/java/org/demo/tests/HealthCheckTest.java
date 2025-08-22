package org.demo.tests;

import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import org.demo.helper.ApiHelper;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HealthCheckTest {

    ApiHelper api;
    ValidatableResponse res;
    JsonPath jsonResponse;

    @BeforeTest
    public void setUp(){
        api = new ApiHelper();
    }

    @Test(description = "Verify Health of the Api")
    public void checkHealthOFApi(){
        res = api.healthCheck();
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertEquals(jsonResponse.getString("status"), "up", "Health check status mismatch");
    }
}
