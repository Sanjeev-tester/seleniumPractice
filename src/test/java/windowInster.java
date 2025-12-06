import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class windowInster {
    @Test
    public void dom() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement host=driver.findElement(By.cssSelector("div#shadow_host"));
        System.out.println(host);
        SearchContext context=host.getShadowRoot();

        WebElement txtvalue=context.findElement(By.cssSelector("span#shadow_content"));
        System.out.println(txtvalue.getText());



    }
}
