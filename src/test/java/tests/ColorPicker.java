package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ColorPicker extends BaseTest {          // ← your base class that creates the driver

    private WebDriver driver;

    // Read an element's colour property and return it as hex
    private String hexOf(WebElement el, String cssProperty) {
        return Color.fromString(el.getCssValue(cssProperty)).asHex();
    }

    // Read an element's colour property as java.awt.Color, so we can check red/green/blue numbers
    private java.awt.Color rgbOf(WebElement el, String cssProperty) {
        return Color.fromString(el.getCssValue(cssProperty)).getColor();
    }

    @Test
    public void colorpick() throws IOException {
        driver = DriverFactory.getDriver();
        driver.get("https://the-internet.herokuapp.com/challenging_dom");

        // 1. Locate each button by CLASS (ids change on every load)
        WebElement darkBtn   = driver.findElement(By.cssSelector("a.button:not(.alert):not(.success)"));
        WebElement alertBtn  = driver.findElement(By.cssSelector("a.button.alert"));
        WebElement successBtn = driver.findElement(By.cssSelector("a.button.success"));

        // 2. Print text | raw value | hex for each
        for (WebElement btn : new WebElement[]{darkBtn, alertBtn, successBtn}) {
            System.out.println(btn.getText() + " | "
                    + btn.getCssValue("background-color") + " | "
                    + hexOf(btn, "background-color"));
        }

        // 3. Assert all three colours are different
        Set<String> colours = new HashSet<>();
        colours.add(hexOf(darkBtn, "background-color"));
        colours.add(hexOf(alertBtn, "background-color"));
        colours.add(hexOf(successBtn, "background-color"));
        Assert.assertEquals(colours.size(), 3, "Button colours are not all different");

        // 4. Assert each colour is the RIGHT family, using RGB numbers
        java.awt.Color dark = rgbOf(darkBtn, "background-color");
        Assert.assertTrue(dark.getRed() < 100 && dark.getGreen() < 100 && dark.getBlue() < 100,
                "First button is not dark: " + dark);

        java.awt.Color alert = rgbOf(alertBtn, "background-color");
        Assert.assertTrue(alert.getRed() > 200 && alert.getRed() > alert.getGreen() && alert.getRed() > alert.getBlue(),
                "Alert button is not red/orange: " + alert);

        java.awt.Color success = rgbOf(successBtn, "background-color");
        Assert.assertTrue(success.getGreen() > success.getRed() && success.getGreen() > success.getBlue(),
                "Success button is not green: " + success);

        // 5. Heading styles
        WebElement heading = driver.findElement(By.tagName("h3"));
        System.out.println("Heading: " + heading.getText()
                + " | font-size: " + heading.getCssValue("font-size")
                + " | font-weight: " + heading.getCssValue("font-weight")
                + " | colour: " + hexOf(heading, "color"));

        // 6. Element screenshot of the first button, date-only file name
        Path folder = Paths.get("screenshots");
        Files.createDirectories(folder);
        File src = darkBtn.getScreenshotAs(OutputType.FILE);
        Path dest = folder.resolve("button_" + LocalDate.now() + ".png");
        Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot saved: " + dest.toAbsolutePath());

        // 7. Bonus: refresh, the texts may change but the colours must not
        String alertHexBefore = hexOf(alertBtn, "background-color");
        String alertTextBefore = alertBtn.getText();

        driver.navigate().refresh();
        WebElement alertAfter = driver.findElement(By.cssSelector("a.button.alert"));   // re-find after refresh

        System.out.println("Alert text before/after: " + alertTextBefore + " / " + alertAfter.getText());
        Assert.assertEquals(hexOf(alertAfter, "background-color"), alertHexBefore,
                "Alert button colour changed after refresh");
    }
}