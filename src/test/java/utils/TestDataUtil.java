package utils;

public class TestDataUtil {

    public static final String MAIL = "ayten777@gmail.com";
    public static final String PASSWORD = "Ayten777)";

    public static String generateUniqueEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }
}