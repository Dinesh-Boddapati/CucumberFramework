package org.example;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.*;

public class LoginSteps {

    WebDriver driver;

    @Given("user is on the login page")
    public void user_is_on_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        driver.getCurrentUrl().equals("https://www.saucedemo.com/");

    }

    @When("user enters valid username in the username field")
    public void user_enters_valid_username() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
    }

    @And("user enters valid password in the password field")
    public void user_enters_valid_password() {
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("user clicks on the login button")
    public void user_clicks_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("user is logged in successfully")
    public void user_logged_in_successfully() {
        boolean loggedIn = driver.findElement(By.className("app_logo")).isDisplayed();
        assertTrue("Login failed!", loggedIn);
        driver.quit();
    }

    @When("user enters invalid username in the username field")
    public void user_enters_invalid_username() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
    }

    @And("user enters invalid password in the password field")
    public void user_enters_invalid_password() {
        driver.findElement(By.id("password")).sendKeys("wrong_password");
    }

    @Then("user is not logged in to the application")
    public void user_not_logged_in() {
        boolean errorVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();
        assertTrue("Expected login to fail, but it didn't!", errorVisible);
        driver.quit();
    }
}

