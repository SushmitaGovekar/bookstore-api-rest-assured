package org.demo;

import java.util.Random;

public class TestUtils {

    public static String getRandomEmail(){
        int randomNum = new Random().nextInt(10000); // 0 - 9999
        return "test" + randomNum + "@example.com";
    }
}
