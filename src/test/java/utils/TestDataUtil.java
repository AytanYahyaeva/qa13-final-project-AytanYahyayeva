package utils;

public class TestDataUtil {

    public static final String MAIL = "ayten777@gmail.com";
    public static final String PASSWORD = "Ayten777)";

    public static final String REG_PASSWORD = "Ayt1122";

    public static final String FIRST_NAME = "Ayten";
    public static final String LAST_NAME = "Yahyayeva";
    public static final String COMPANY = "Unibank";
    public static final String ADDRESS_1 = "street 23";
    public static final String ADDRESS_2 = "street 24";
    public static final String CITY = "Sumgait";
    public static final String POST_CODE = "5005";
    public static final String COUNTRY = "Azerbaijan";
    public static final String REGION = "Sumqayit";

    public static String generateUniqueEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }



}