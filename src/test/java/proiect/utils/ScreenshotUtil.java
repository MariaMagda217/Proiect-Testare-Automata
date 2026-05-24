package proiect.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {

    public static Path takeScreenshot(WebDriver driver, String fileName) {
        if (driver == null) {
            return null;
        }
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            Path dir = Paths.get("reports", "screenshots");
            Files.createDirectories(dir);
            Path dest = dir.resolve(fileName + ".png");
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
