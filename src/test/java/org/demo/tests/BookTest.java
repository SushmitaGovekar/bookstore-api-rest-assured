package org.demo.tests;

import com.google.gson.JsonObject;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ValidatableResponse;
import org.demo.JsonFileReader;
import org.demo.helper.ApiHelper;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;

public class BookTest {

    ApiHelper api;
    ValidatableResponse res;
    JsonPath jsonResponse;
    String token;
    int bookId;
    String email;
    String password;
    JsonFileReader jsonFileReader;

    @BeforeTest
    public void setUp(){
        api = new ApiHelper();
        email= api.rb.pReader.getProperty("email");
        password = api.rb.pReader.getProperty("password");
        token = api.login(email, password).extract().jsonPath().getString("access_token");
        jsonFileReader = new JsonFileReader();
    }

    @Test(priority = 0, description = "Verify new book created")
    public void createNewBook() throws FileNotFoundException {
        res = api.createBook(token);
        jsonResponse = res.extract().jsonPath();

        bookId = jsonResponse.getInt("id");
        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertNotNull(bookId, "id not generated");
    }

    @Test(priority = 1, description = "Verify create book throws error on providing invalid token")
    public void createBookWithInvalidToken() throws FileNotFoundException {
        res = api.createBook("invalid token");
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 403);
        Assert.assertEquals(jsonResponse.getString("detail"), "Invalid token or expired token");
    }

    @Test(priority = 2, description = "Verify with valid id book details is retrieved")
    public void GetBookByValidId() throws FileNotFoundException {
        JsonObject jsonObj = jsonFileReader.readJSONFiles("/resource/json-files/createBook.json");

        res = api.getBook(bookId, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertEquals(jsonResponse.getString("name"), jsonObj.getAsJsonObject().get("name").getAsString());
        Assert.assertEquals(jsonResponse.getString("author"), jsonObj.getAsJsonObject().get("author").getAsString());
        Assert.assertEquals(jsonResponse.getString("published_year"), jsonObj.getAsJsonObject().get("published_year").getAsString());
        Assert.assertEquals(jsonResponse.getString("book_summary"), jsonObj.getAsJsonObject().get("book_summary").getAsString());
    }

    @Test(priority = 3, description = "Verify get book api throws error, when non existing id provided")
    public void GetBookByNonExistingId(){
        res = api.getBook(0, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 404);
        Assert.assertEquals(jsonResponse.getString("detail"), "Book not found");
    }

    @Test(priority = 4, description = "Verify get book api throws error on providing invalid token")
    public void GetBookByInvalidToken(){
        res = api.getBook(bookId, "invalid token");
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 403);
        Assert.assertEquals(jsonResponse.getString("detail"), "Invalid token or expired token");
    }

    @Test(priority = 5, description = "Verify with valid id book details is updated")
    public void updateBookByValidId() throws FileNotFoundException {
        JsonObject jsonObj = jsonFileReader.readJSONFiles("/resource/json-files/updateBook.json");

        res = api.updateBook(bookId, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertEquals(jsonResponse.getString("name"), jsonObj.getAsJsonObject().get("name").getAsString());
        Assert.assertEquals(jsonResponse.getString("author"), jsonObj.getAsJsonObject().get("author").getAsString());
        Assert.assertEquals(jsonResponse.getString("published_year"), jsonObj.getAsJsonObject().get("published_year").getAsString());
        Assert.assertEquals(jsonResponse.getString("book_summary"), jsonObj.getAsJsonObject().get("book_summary").getAsString());
    }

    @Test(priority = 6, description = "Verify update book api throws error, when non existing id provided")
    public void updateBookByNonExistingBookId() throws FileNotFoundException {
        res = api.updateBook(0, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 404);
        Assert.assertEquals(jsonResponse.getString("detail"), "Book not found");
    }

    @Test(priority = 7, description = "Verify update book throws error on providing invalid token")
    public void updateBookWithInvalidToken() throws FileNotFoundException {
        res = api.updateBook(bookId, "invalid token");
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 403);
        Assert.assertEquals(jsonResponse.getString("detail"), "Invalid token or expired token");
    }

    @Test(priority = 8, description = "Verify with valid id, book details is deleted")
    public void DeleteBookByValidId(){
        res = api.deleteBook(bookId, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertEquals(jsonResponse.getString("message"),"Book deleted successfully");
    }

    @Test(priority = 9, description = "Verify delete book api throws error, when non existing id provided")
    public void DeleteBookByNonExistingId(){
        res = api.deleteBook(0, token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 404);
        Assert.assertEquals(jsonResponse.getString("detail"), "Book not found");
    }

    @Test(priority = 10, description = "Verify delete book api throws error on providing invalid token")
    public void DeleteBookWithInvalidToken(){
        res = api.deleteBook(bookId, "invalid token");
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 403);
        Assert.assertEquals(jsonResponse.getString("detail"), "Invalid token or expired token");
    }

    @Test(priority = 11, description = "Verify all book details is retrieved")
    public void GetAllBooks(){
        res = api.getAllBooks(token);
        jsonResponse = res.extract().jsonPath();

        Assert.assertEquals(res.extract().statusCode(), 200);
        Assert.assertFalse(jsonResponse.getList("books").isEmpty());
    }
}
