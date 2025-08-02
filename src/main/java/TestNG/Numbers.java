//package TestNG;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//
//import javax.xml.transform.Source;
//
//public class Numbers {
//
//    @Test
//    public void Num () {
//
//        WebDriver driver =new ChromeDriver();
//
//        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//        System.out.println("Done");
//    }
//    @Test(groups = {"done"})
//    public void star(){
//        System.out.println("This is main star");
//    }
//
//    @AfterTest
//    public void add () {
//        System.out.println("Add 1 number");
//    }
//
//    @BeforeSuite
//    public void begin() {
//        System.out.println("Begin Test");
//    }
//
//   @Parameters({"users"})
//    @Test
//    public void paramet(String name){
//        System.out.println("user name:"+name);
////       System.out.println("Password"+pwd);
//    }
//
//}





package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Numbers {


    @Test
    public void Num() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println("Done");
        driver.quit(); // always quit the browser
    }

    @Test(groups = {"done"})
    public void star() {
        System.out.println("This is main star");
    }

    @AfterTest
    public void add() {
        System.out.println("Add 1 number");
    }

    @Parameters({"users","password"}) // Refer to testng.xml parameters
    @Test
    public void paramet(String name , String pwd) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys(name);
        driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(pwd);
        System.out.println("Username: " + name);
        System.out.println("Password: " + pwd);
    }
}
