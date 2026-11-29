package utils;

public class TestDataUtil {

    public static String generateUniqueEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }
}