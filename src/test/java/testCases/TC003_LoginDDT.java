package testCases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	//dataProviderClass getting data provide from different class.

	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class)
	
	public void verify_loginDDT(String email, String password, String exp)
	{
		logger.info("***** Started TC003 LoginDDT *******");
		try
		{
		//Home Page
				HomePage hp = new HomePage(driver);
				hp.clickMyAccount();
				hp.clickLogin();
				
				//Login Page
				LoginPage lp =new LoginPage(driver);
				lp.setEmail(email);
				lp.setPassword(password);
				lp.clickLogin();
					
				//My Account Page
				
				MyAccountPage macc = new MyAccountPage(driver);
				boolean targetPage=macc.isMyAccountPageExists();
				
				
				if(exp.equalsIgnoreCase("Valid"))
				{
					if(targetPage==true)
					{
						macc.clickLogout();
						Assert.assertTrue(true);
					}
					else
					{
						Assert.assertTrue(false);
					}
				}
				if(exp.equalsIgnoreCase("Invalid"))
				{
					if(targetPage==true)
					{
						macc.clickLogout();
						Assert.assertTrue(false);
					}
					else
					{
						Assert.assertTrue(true);
					}
			
				}
		}
		catch (Exception e)
		{
			Assert.fail();
			System.out.println("Not executing");
		}
		
		logger.info("***** Finished TC-003_LoginDDT Test *********");
				
	}
	

}
