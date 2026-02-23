package main.Data;

import java.util.Random;


/**
 * Generates dynamic test data.
 */
public class TestData {
	
	private static Random random = new Random();

    public static final String PASSWORD = "Asd123!@#";

    private static String[] firstNames = {
            "Noor", "Layan", "Reem", "Sara"
    };

    private static String[] lastNames = {
            "Ahmad", "Omar", "Firas", "Ali"
    };

    public static String getRandomFirstName() {
        return firstNames[random.nextInt(firstNames.length)];
    }

    public static String getRandomLastName() {
        return lastNames[random.nextInt(lastNames.length)];
    }

    public static String generateEmail(String first, String last) {
        return first.toLowerCase() + last.toLowerCase() + random.nextInt(10000) + "@gmail.com";
    }

}
