package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.Homepage;
import pageobjects.Registrationpage;
import testbase.Baseclass;

public class Registrationtest extends Baseclass{
	/*@Test
	public void verify_account_registration()
	{
	Homepage hp=new Homepage(driver);
	hp.clickMyAccount();
	hp.clickRegister();

	Registrationpage regpage=new Registrationpage(driver);

	regpage.setFirstName(randomeString().toUpperCase());
	regpage.setLastName(randomeString().toUpperCase());
	regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
	regpage.setTelephone(randomeNumber());

	String password=randomAlphaNumeric();

	regpage.setPassword(password);
	regpage.setConfirmPassword(password);

	regpage.setPrivacyPolicy();
	regpage.clickContinue();

	String confmsg=regpage.getConfirmationMsg();
	Assert.assertEquals(confmsg, "Your Account Has Been Created!");

	}*/
	@Test(groups= {"regression","master"})
	public void verify_account_registration()
	{
	logger.info("***** Starting TC001_AccountRegistrationTest  ****");
	logger.debug("This is a debug log message");
	try
	{
	Homepage hp=new Homepage(driver);
	hp.clickMyAccount();
	logger.info("Clicked on MyAccount Link.. ");

	hp.clickRegister();
	logger.info("Clicked on Register Link.. ");

	Registrationpage regpage=new Registrationpage(driver);

	logger.info("Providing customer details...");
	regpage.setFirstName(randomeString().toUpperCase());
	regpage.setLastName(randomeString().toUpperCase());
	regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
	regpage.setTelephone(randomeNumber());

	String password=randomAlphaNumeric();

	regpage.setPassword(password);
	regpage.setConfirmPassword(password);

	regpage.setPrivacyPolicy();
	regpage.clickContinue();

	logger.info("Validating expected message..");

	String confmsg = regpage.getConfirmationMsg();
	Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Confirmation message mismatch");

	logger.info("Test passed");
	}
	catch (Exception e)
	{
	logger.error("Test failed: " + e.getMessage());
	Assert.fail("Test failed: " + e.getMessage());
	}
	finally
	{
	logger.info("***** Finished TC001_AccountRegistrationTest *****");
	}
	}

}
