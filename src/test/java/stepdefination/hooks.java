package stepdefination;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {

	
	 
	@Before ()
	public void check1() {
		System.out.println("Check Logo name at hook 1st level  ");
	}
	
	@Before ("@Loginfetaure or @Registartionfeature" )
	public void check2() {
		System.out.println("Check Logo name at hook smoke and sanity ********** ");
	}
	
	
  	@After()
  	public void tearDown() {
  		System.out.println("Closing the browser ****-----***");
  		
  	}
	
}
