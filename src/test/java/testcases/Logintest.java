package testcases;

import org.testng.annotations.Test;


import pageobjects.Homepage;
import pageobjects.Loginpage;
import testbase.Baseclass;

public class Logintest extends Baseclass{
	@Test(groups= {"sanity","master"})
	public void acc_login()
	{
		logger.info("Starting TC001 Logintest");
		logger.debug("this is debug message");
		try
		{
		Homepage hp=new Homepage(driver);
		hp.clickMyAccount();
		logger.info("clicked on my account link");
		
		hp.clicklogin();
		logger.info("clicked on login");
		
		Loginpage lg=new Loginpage(driver);
		
		logger.info("providing details");
		lg.setEmail("abc129fyt@gmail.com");
		lg.setPassword("vino@123");
		lg.setLogin();
		logger.info("Verifying Details");
		logger.info("Test passed");
		
		
		}
		catch(Exception e)
		{
			logger.error("Test Failed "+e.getMessage());
			
		}
		finally
		{
			logger.info("finished TC001 logintest");
		}
	}
	}

