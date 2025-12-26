	package tests;

	import base.BaseTest;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import pages.LoginPage;

	public class InvalidLoginTest extends BaseTest {

	    @Test
	    public void invalidLoginTest() {

	        LoginPage login = new LoginPage(driver);
	        login.login("standard_user", "wrong_password");

	        Assert.assertTrue(
	                login.getErrorMessage().contains("Username and password do not match"),
	                "Error message not displayed for invalid login"
	        );
	    }
	}



