package org.demo;
import com.google.gson.JsonObject;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import java.util.Collections;

import static io.restassured.RestAssured.given;


public class RequestBuilder {

    RequestSpecification request;
    public PropertyReader pReader;
    String baseUrl;

    public RequestBuilder(String filePath){

        pReader = new PropertyReader(filePath);
        baseUrl = pReader.getProperty("url");

        request = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri(baseUrl)
                .addFilter(new AllureRestAssured())
                .build();
    }

    public ValidatableResponse postRequest(JsonObject jsonRequestBody, String url, String token){
        return given()
                .spec(request).log().all()
                .auth().oauth2(token)
                .body(jsonRequestBody.toString())
                .when()
                .post(url)
                .then().log().all();
    }

    public ValidatableResponse postRequestWithoutToken(JsonObject jsonRequestBody, String url){
        return given()
                .spec(request).log().all()
                .body(jsonRequestBody.toString())
                .when()
                .post(url)
                .then().log().all();
    }

    public ValidatableResponse putRequest(JsonObject jsonRequestBody, String url, String token){
        return given()
                .spec(request).log().all()
                .auth().oauth2(token)
                .body(jsonRequestBody.toString())
                .when()
                .put(url)
                .then().log().all();
    }

    public ValidatableResponse getRequest(String url, String token){
        System.out.println("print token: "+ token);
        return given()
                .spec(request).log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .get(url)
                .then().log().all();
    }

    public ValidatableResponse getRequestWithoutToken(String url){
        return given()
                .spec(request).log().all()
                .when()
                .get(url)
                .then().log().all();
    }

    public ValidatableResponse deleteRequest(String url, String token){
        return given()
                .spec(request).log().all()
                .auth().oauth2(token)
                .when()
                .delete(url)
                .then().log().all();
    }
}
