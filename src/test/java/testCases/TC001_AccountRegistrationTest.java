package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	
	
	@Test (groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info(" *** Starting TC001_AccountRegistrationTest ***");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account link");
		
		hp.clickRegister();
		logger.info("Clicked on Registration Link");
		
		
		AccountRegistrationPage regPage= new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details......");
		regPage.setFirstName("Jeevan");
		regPage.setLastName("Reddy");
		regPage.setemail(randomString()+"@gmail.com");
		regPage.setTelephone(randomNumber());
		
		String password = randomAlphaNumeric();
		
		
		regPage.setPassword(password);
		regPage.setConfirmPassword(password);
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		
		
		logger.info("Validating Expected message");
		String confmsg =regPage.getConfirmationMsg();
		
		if (confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed");
			logger.debug("Debug logs....");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		
		}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		
		logger.info("Test Execution of TC001_AccountRegistrationTest is completed");
		
	}
	
	
}
