package Utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

public class AllureUtil {

    private AllureUtil() {
        // Prevent object creation
    }

    /**
     * Attach Screenshot to Allure Report
     */
    public static void attachScreenshot(byte[] screenshot) {

        Allure.addAttachment(
                "Screenshot",
                new ByteArrayInputStream(screenshot)
        );
    }

    /**
     * Attach any text information
     */
    public static void attachText(String title,String text){

        Allure.addAttachment(title,text);

    }

}