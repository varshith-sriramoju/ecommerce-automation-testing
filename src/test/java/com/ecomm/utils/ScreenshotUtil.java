package com.ecomm.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileOutputStream;

public class ScreenshotUtil {
    public static byte[] takeScreenshot(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] src = ts.getScreenshotAs(OutputType.BYTES);
            // also save as file for local debugging
            File file = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("target/screenshots/" + System.currentTimeMillis() + ".png");
            dest.getParentFile().mkdirs();
            try (FileOutputStream fos = new FileOutputStream(dest)) {
                fos.write(src);
            }
            return src;
        } catch (Exception e) {
            return new byte[0];
        }
    }
}
