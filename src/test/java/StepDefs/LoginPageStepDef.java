package StepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Background;
import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginPageStepDef {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setup() {
        driver = new ChromeDriver();
    }

//    @After
//    public void teardown(){
//        if(driver!=null){
//            driver.quit();
//        }
//    }


    @Given("I am on the OpenCart login page")
    public void i_am_on_the_open_cart_login_page() {
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        loginPage = new LoginPage(driver);
    }

    @Given("I have entered valid username and  password")
    public void i_have_entered_valid_userbname_and_password() {
        loginPage.enterEmail("Omkar@gmail.com");
        loginPage.enterPassword("SurePayCh@x1");
    }

    @When("I click on the login button")
    public void I_have_Click_On_the_login_button() {
        loginPage.ClickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void I_should_be_logged_in_successfully() {
        Assert.assertEquals(LoginPage.CheckLogoutLink(),true);
    }

    @Given("I have entered invalid {string} and {string}")
    public void i_have_entered_invalid_and(String username, String password) {
        loginPage.enterEmail(username);
        loginPage.enterPassword(password);
    }

    @Then("I should see an error message indicating {string}")
    public void i_should_see_an_error_message_indicating(String errorMessage) {
        Assert.assertEquals(driver.findElement(By.cssSelector(".alert-danger")).isDisplayed(),true);
    }

    @When ("I click on the \"Forgotten Password\" link")
    public void i_click_on_the_forgotten_password_link() {
        loginPage.clickForgotPasswordLink();
    }

    @Then("I should be redirted to the password reset page")
    public void i_should_be_redirected_to_the_password_reset_page(){
      Assert.assertTrue(loginPage.getForgotPwdPageURL().contains("accountforgotten"));
    }






}
