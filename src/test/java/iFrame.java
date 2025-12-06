import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class iFrame {
    WebDriver driver;
    Actions action;

    @BeforeMethod
    public void preqi(){
        driver=new ChromeDriver();
        driver.get("https://jqueryui.com/tooltip/");
        driver.manage().window().maximize();

    }
    @Test(retryAnalyzer=testRetry.class)
    public void next() throws IOException {
//        TakesScreenshot screen=(TakesScreenshot)driver;
//        File src=screen.getScreenshotAs(OutputType.FILE);
//        String path=System.getProperty("user.dir")+"//Screenshots//"+System.currentTimeMillis()+".png";
//        FileUtils.copyFile(src,new File(path));

        action=new Actions(driver);
        WebElement frame1=driver.findElement(By.cssSelector("iframe.demo-frame"));
        driver.switchTo().frame(frame1);
        WebElement inputage=driver.findElement(By.id("age"));
        inputage.sendKeys(Keys.PAGE_DOWN);
        action.moveToElement(inputage).perform();
        String toolTip=driver.findElement(By.cssSelector("div.ui-tooltip-content")).getText();
//        System.out.println(toolTip.getText());
        Assert.assertEquals(toolTip,"We ask for your age only for statistical purposes.");

        driver.switchTo().defaultContent();
        String parent=driver.findElement(By.cssSelector("h1.entry-title")).getText();
        System.out.println(parent);
        Assert.assertEquals(parent,"Tooltip");







    }
}
