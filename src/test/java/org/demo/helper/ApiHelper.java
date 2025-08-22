package org.demo.helper;

import com.google.gson.JsonObject;
import io.restassured.response.ValidatableResponse;
import org.demo.JsonFileReader;
import org.demo.RequestBuilder;

import java.io.FileNotFoundException;

public class ApiHelper {
    public RequestBuilder rb;
    JsonFileReader jsonFileReader;

    public ApiHelper(){
        rb = new RequestBuilder(System.getProperty("user.dir") +"/resource/env/qa.properties");
        jsonFileReader = new JsonFileReader();
    }

    public ValidatableResponse createBook(String token) throws FileNotFoundException {
        JsonObject jsonObj = jsonFileReader.readJSONFiles("/resource/json-files/createBook.json");

        return rb.postRequest(jsonObj, "/books/", token);
    }

    public ValidatableResponse updateBook(int bookId, String token) throws FileNotFoundException {
        JsonObject jsonObj = jsonFileReader.readJSONFiles("/resource/json-files/updateBook.json");
        return rb.putRequest(jsonObj, "/books/"+bookId, token);

    }

    public ValidatableResponse deleteBook(int bookId, String token){
        return rb.deleteRequest("/books/"+bookId, token);
    }

    public ValidatableResponse getBook(int bookId, String token){
        return rb.getRequest("/books/"+bookId, token);
    }

    public ValidatableResponse getAllBooks(String token){
        return rb.getRequest("/books/", token);
    }

    public ValidatableResponse signup(String email, String password){
        JsonObject jsonObj = new JsonObject();
        jsonObj.addProperty("email", email);
        jsonObj.addProperty("password", password);

        return rb.postRequestWithoutToken(jsonObj, "/signup");
    }

    public ValidatableResponse login(String email, String password){
        JsonObject jsonObj = new JsonObject();
        jsonObj.addProperty("email", email);
        jsonObj.addProperty("password", password);

        return rb.postRequestWithoutToken(jsonObj, "/login");
    }

    public ValidatableResponse healthCheck(){
        return rb.getRequestWithoutToken("/health");
    }
}
