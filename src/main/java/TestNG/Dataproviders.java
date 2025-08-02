package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviders {

    WebDriver driver = new ChromeDriver();

    @Test
    public void site() {

        driver.manage().window().maximize();

    }

    @DataProvider(name ="Find")
        public Object [][] dp() {

        return new Object[][] {
                new Object[]{"Kart","siva123"},
                new Object[]{"King","siva123"},
                new Object[]{"siva","siva123"},

        };
    }

    @Test(dataProvider = "Find")
    public void dpst(String name , String pwd) {
        driver.get("https://www.facebook.com/");

        driver.findElement(By.xpath("//input[@name='email']")).sendKeys(name);
        driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(pwd);
        System.out.println("User logged in");

    }
}
