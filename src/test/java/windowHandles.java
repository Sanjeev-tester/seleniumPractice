import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Set;

public class windowHandles {
    WebDriver driver;
    @BeforeMethod
    public void beforpq(){
        driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

    }
    @Test
    public void afterpg() throws InterruptedException {
//        driver.findElement(By.xpath("//button[contains(text(),'New Tab')]")).click();
        String parentId=driver.getWindowHandle();
        System.out.println(parentId);
        driver.findElement(By.xpath("//button[contains(text(),'New Tab')]")).click();
        System.out.println(driver.getTitle());
        System.out.println(driver.getWindowHandle());
        Set<String> window=driver.getWindowHandles();
        System.out.println(window);
        System.out.println("SIZE OF WINDOW...."+window.size());
        for(String wins:window){
            if(!wins.equalsIgnoreCase(parentId)){

                System.out.println("WINDOW ID...."+wins);
                driver.switchTo().window(wins);
                System.out.println("current focus of window..."+driver.getWindowHandle());
                System.out.println("current focus of window..."+driver.getTitle());
                driver.close();



            }
        }
        driver.switchTo().window(parentId);
        Thread.sleep(2000);
        driver.findElement(By.id("PopUp")).click();
        Thread.sleep(5000);
        Set<String> pop=driver.getWindowHandles();
        System.out.println("Current window focus..."+pop);
        for(String opp:pop){
            if(!opp.equalsIgnoreCase(parentId)){
                driver.switchTo().window(opp);
                System.out.println(parentId);
                System.out.println(opp);
                System.out.println("Currenct window focus"+driver.getTitle());
                driver.close();
            }
        }
        driver.quit();

    }

}
