package StepsDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.http.WebSocket;
import java.time.Duration;

public class LoginDemoSteps {

    WebDriver driver = null;

    @Given("browser is open")
    public void browserIsOpen() {

        System.out.println("Inside Step BROWSER IS OPEN");

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
    }

    @And("user is on login page")
    public void user_is_on_login_page() {

        driver.navigate().to("https://www.saucedemo.com/");

    }

    @When("user enters {string} and {string}")
    public void user_enters_username_and_password(String username, String password) {

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("user clicks on login")
    public void user_clicks_on_login() {
        driver.findElement(By.id("login-button")).click();

    }

    @Then("user is navigated to the home page")
    public void user_is_navigated_to_the_home_page() throws InterruptedException {

        driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        Thread.sleep(2000);
        driver.close();
        driver.quit();

    }


}

