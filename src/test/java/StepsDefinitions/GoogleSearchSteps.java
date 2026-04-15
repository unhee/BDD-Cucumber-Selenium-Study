package StepsDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.sql.Time;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleSearchSteps {
/*
    WebDriver driver = null;
    @Given("browser is open")
    public void browser_is_open() {
        System.out.println("Starting - browser is open");

      //  System.setProperty("webdriver.chrome.driver",
         //       "/Users/cex/Projects/BDD/src/test/resources/drivers/chromedriver");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

      //  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
       // driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        System.out.println("Ending - browser is open");
    }

    @And("user is on google search page")
    public void user_is_on_google_search_page() {
        driver.navigate().to("https://www.google.com/?hl=en");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // aceita ou rejeita cookies em qualquer idioma
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Accept') or contains(.,'Aceitar') or contains(.,'Reject') or contains(.,'Rejeitar')]")
        )).click();

    }

    @When("user enters a text in google search box")
    public void user_enters_a_text_in_google_search_box() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

    }

    @When("hits Enter")
    public void hits_enter() {

        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);

    }

    @Then("user is navigated to the Search Results page")
    public void user_is_navigated_to_the_search_results_page() {

        driver.getPageSource().contains("Cucumber is a tool for running automated acceptance tests, written in plain language. Because they're written in plain language, they can be read by anyone");
        driver.close();
        driver.quit();
    }


 */
}
