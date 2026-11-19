package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.driverFactory;
import utilities.utilityFetchProperty;

import java.io.IOException;

public class loginPage {
    static WebDriver driver;
    public static void setup() throws IOException {
       // driver=new ChromeDriver();
        driverFactory.initializeddriver();
       // driver.get("https://www.saucedemo.com/");
        driverFactory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url"));
//        driver.manage().window().maximize();
driverFactory.getDriver().manage().window().maximize();
    }
public static void logintest(String Username,String Password  ){

    driverFactory.getDriver().findElement(By.xpath("//input[@id='user-name']")).sendKeys(Username);
    driverFactory.getDriver().findElement(By.xpath("//input[@id='password']")).sendKeys(Password);
    driverFactory.getDriver().findElement(By.xpath("//input[@id='login-button']")).click();
}
public static void productpage(){
        String actual=driverFactory.getDriver().findElement(By.xpath("//span[@class='title']")).getText();
        String expected="products";
        if(actual.equals(expected)){
            System.out.println("login successfull for product pagge");
        }
        else {
            System.out.println("failed");
        }
}
}
