package TestNG;

import net.bytebuddy.dynamic.TypeResolutionStrategy;
import org.testng.annotations.*;

public class Animaltest {
    @Test
    public void cat(){
        System.out.println("this is cat");
    }
@Test()
public void Animal() {

    System.out.println("this is forest Animal");

}
@Test(dependsOnMethods = "cat")
    public void birds(){
    System.out.println("this is bird");
}
@BeforeTest
    public void bfm(){
    System.out.println("I  am printing the 1st of test");
}

@AfterSuite

    public void close() {
    System.out.println("Close Window");
}

@BeforeMethod

    public void ani() {
    System.out.println("Method start");
}
}
