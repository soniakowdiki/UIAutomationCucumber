package org.example.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SampleSteps {

    private WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("^I open the ToolsQA site$")
    public void i_open_the_tools_qa_site() {
        driver.get("https://demoqa.com/");
        driver.manage().window().maximize();
    }

    @Then("^the page title contains \"([^\"]*)\"$")
    public void the_page_title_contains(String expected) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[contains(text(),'Elements')]")));
        String title = driver.getTitle();
        Assert.assertTrue("Title did not contain expected text. Actual title: " + title, title.contains(expected));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h5[contains(text(),'Elements')]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Text Box')]")));
    }
}
