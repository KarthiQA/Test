package TestNG;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class GeoClass {
    @BeforeClass
    public void bfclsd(){
        System.out.println("this ic clsssssss");
    }
    @Test(timeOut = 900000)
    public void demo(){
        System.out.println("this is demo class");
    }
    @Test(groups = {"done"})
    public void show(){
        System.out.println("geo classssss");
    }

    @BeforeSuite
    public void begin() {
        System.out.println("Begin Test");
    }


}
