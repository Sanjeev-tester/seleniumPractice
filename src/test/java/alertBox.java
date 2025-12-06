import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class alertBox {
    @Test
    public void alert() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.id("alertBtn")).click();
        Alert rr = driver.switchTo().alert();
        String st = rr.getText();

        Assert.assertEquals(st, "I am an alert box!");
        rr.accept();
        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
        Alert simple = driver.switchTo().alert();
        String str = simple.getText();
        Assert.assertEquals(str, "Press a button!");
        simple.dismiss();
        Thread.sleep(1000);

//        driver.findElement(By.xpath("//button[@id='confirmBtn']"));
//        Alert simple0=driver.switchTo().alert();
//        String str1=simple.getText();
//        Assert.assertEquals(str1,"I am an alert box!");
//        simple0.dismiss();
//        Thread.sleep(1000);

        driver.findElement(By.id("promptBtn")).click();
        Alert simple1 = driver.switchTo().alert();
        String simple3 = simple1.getText();
        simple1.sendKeys("Welcome");
        simple1.accept();
        String displaytext = driver.findElement(By.cssSelector("p#demo")).getText();
        Thread.sleep(1000);
        Assert.assertTrue(displaytext.contains("Welcome"));
    }
}
