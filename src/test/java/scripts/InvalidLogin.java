package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.LoginPage;

public class InvalidLogin extends BaseClass {
    @Test
    public void invalidLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("invalidEmail"), readProperty.getData("invalidPassword"));
        
        // Assertion: Verify that the error message is displayed
        Assert.assertTrue(lp.getErrorMessage().isDisplayed(), "Error message for invalid login is not visible.");
    }
}