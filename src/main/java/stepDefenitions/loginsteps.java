package stepDefenitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginPage;

import java.io.IOException;

public class loginsteps {
    @Given("In my login page")
    public void in_my_login_page() throws IOException {

//        WebDriver driver=new ChromeDriver();
//        driver.get("https://www.saucedemo.com/");
        loginPage.setup();
    }

    @When("I enter valid username {} and password {}")
    public void iEnterValidUsernameAndPassword(String username, String password) {
        loginPage.logintest(username,password);
    }

    @Then("I should be logged in successfully or unsuccessfully")
    public void iShouldBeLoggedInSuccessfullyOrUnsuccessfully() {

        loginPage.productpage();
    }

//
//
//    @Then("I should be logged in successfully")
//    public void i_should_be_logged_in_successfully() {
//
//        loginPage.productpage();
//    }


//    @When("I enter valid username {string} and password {string}")
//    public void iEnterValidUsernameAndPassword(String username, String password) {
//        loginPage.logintest(username,password);
//    }



}
