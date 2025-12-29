package org.example.PageObjects;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public  static WebDriver driver;
    private Properties p;

public void setup(String br) throws IOException {
    FileReader f = new FileReader("src/main/java/org/example/Resources/Config.properties");
    p = new Properties();
    p.load(f);

    if (br == null || br.isEmpty()) {
        throw new IllegalArgumentException("Browser cannot be empty");

    }
    switch (br.toLowerCase()) {
        case "chrome":
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            break;

        case "Edge":
            WebDriverManager.edgedriver().setup();
            EdgeOptions e1 = new EdgeOptions();
            e1.addArguments("--guest", "--remote-allow-origins=*");
            driver = new EdgeDriver(e1);
            break;

        case "Firefox":
            driver = new FirefoxDriver();
            break;

        default:
            throw new IllegalArgumentException("Unsupported browser: " + br);

    }
    driver.manage().deleteAllCookies();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get(p.getProperty("URL"));
}
public void teardown(){
    if(driver!=null){
        driver.quit();
    }
}





}

