package org.demo;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class JsonFileReader {

    public JsonObject readJSONFiles(String fileName) throws FileNotFoundException {

        System.out.println("Reading json file from file path : " + fileName);

        String filePath = System.getProperty("user.dir") +fileName;
        JsonElement jsonElement = JsonParser.parseReader(new FileReader(filePath));

        return jsonElement.getAsJsonObject();
    }
}
