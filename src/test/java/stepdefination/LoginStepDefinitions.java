package stepdefination;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinitions {
    
	public WebDriver driver;
	
	@Given("User navigate to any page")
	public void user_lauch_the_browser_with_proper_url() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("navigate to any page and check tooltip of the page");
		 
		 driver = new ChromeDriver();
		 driver.get("https://www.naukri.com/") ;
		 String pagetitle=driver.getTitle();
		 System.out.println(pagetitle);
		 
	}
	
	
	
	
	@Given("validate the company logo")
	public void validate_the_company_logo() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Logo validation start");
	    boolean expected=driver.findElement(By.xpath("//img[contains(@src,'_logo.svg')]")).isDisplayed();
	    System.out.println(expected);
	    
	}

	@Given("Navigate to Login Page")
	public void navigate_to_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("user is navigated to loginpage ");
	}
	@When("User is on login page")
	public void user_is_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}
	
	
	@When("user clciked on login button")
	public void user_clciked_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("click login button started");
		 driver.findElement(By.xpath("//a[text()='Login']")).click();
		 }
	
	
	@Then("User is on login pop up")
	public void User_is_login_pop_up() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("Login pop up statrted ");
		 WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(200));
		 w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[contains(text(),'Google')]")));
		 boolean loginicon=driver.findElement(By.xpath("//span[contains(text(),'Google')]")).isDisplayed();
		 System.out.println(loginicon);
	}
	
	@When("User click on forgot password link")
	public void user_click_on_forgot_password_link() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("click on forgot password link started ");
		 driver.findElement(By.xpath("//a[text()='Forgot Password?']")).click();
		 
	}
	@Then("User should Navigate to forgot password page")
	public void user_should_navigate_to_forgot_password_page() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("i am in forgot password page");
	}
	
	@When("^when user enter email (.+) and password (.+)$")
	public void when_user_enter_email_and_password(String email,String pw) {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("i will run 2 times");
	}
	@When("User click on login button")
	public void user_click_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}
	@Then("User landed on home page")
	public void user_landed_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}

	@Given("user clicks on registartion link")
	public void user_clicks_on_registartion_link() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}
	@Given("user navigate to registration page")
	public void user_navigate_to_registration_page() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}
	@When("user enter detail")
	public void user_enter_detail(List<String> data) {
	    
		 
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		System.out.println(data.get(3));
		
	}
	@Then("click on i am expiericed")
	public void click_on_i_am_expiericed() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}
	@Then("Register now button displayed")
	public void register_now_button_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("hi");
	}

	
	
}