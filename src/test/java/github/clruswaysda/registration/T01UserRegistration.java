package github.clruswaysda.registration;

import com.aventstack.extentreports.Status;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.CaptureScreenshot;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ExtentReportManager;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.time.LocalTime;

public class T01UserRegistration {
    /*

     Weekend Homework Assignment:
        URL: https://claruswaysda.github.io/Registration.html
        You will be provided with user stories and acceptance criteria for the registration form above. Your tasks are as follows:

        Select any two user stories from the provided list
        Write test cases based on the selected user stories and their acceptance criteria
        Create an automated test framework to execute these test cases
        Execute your test cases and generate:

        Extent Report
        Allure Report
        Bug Report (if you find any defects during testing)



    Deliverables:

        Test cases documentation
        Automated test framework code
        Extent and Allure reports
        Bug report (if applicable)

    Submission:

        Push your completed project to your GitHub account
        Share the GitHub repository link with me
     */


    @BeforeMethod
    public void beforeMethod(Method method) {
        ExtentReportManager.createTest(method.getName());
    }

    @AfterMethod
    public void teatDown(ITestResult result) throws InterruptedException {
        Thread.sleep(4000);
        Driver.closeDriver();

        ExtentReportManager.log(Status.INFO, "Test finished at: " + LocalTime.now());
        ExtentReportManager.logResult(result);
        ExtentReportManager.flushReport();
    }


    @Description("Positive Test for registering with valid data")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void positiveTest() {

        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();

        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        registrationPage
                .enterSSN("123-45-6789")
                .enterFirstName("John")
                .enterLastName("Doe")
                .selectGenderFemale()
                .selectJob("tester")
                .uploadCV(path)
                .enterUsername("trialUser123")
                .enterEmail("trialuser@example.com")
                .enterPassword("StrongPass123!")
                .clickRegister();




    }

    // ===================================== User Stroy 2 =============================================

    @Description("Test case TC_001 registering with valid data")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_001_ValidSSN() {

        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to: " + ConfigReader.getProperty("url"));

        RegistrationPage registrationPage = new RegistrationPage();

        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789") //enter a valid SSN
                    .enterFirstName("John")
                    .enterLastName("Doe")
                    .selectGenderFemale()
                    .selectJob("tester")
                    .uploadCV(path)
                    .enterUsername("trialUser123")
                    .enterEmail("trialuser@example.com")
                    .enterPassword("StrongPass123!")
                    .clickRegister();

            Assert.assertEquals(Driver.getDriver().switchTo().alert().getText(), "Form submitted!", "The form didn't submit successfully!");
            ExtentReportManager.log(Status.PASS, "Registration completed successfully with valid SSN.");

        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Test failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_001_Failure");

            throw e;
        }

    }


    @Description("TC_002 - Verify SSN placeholder text is displayed correctly")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void test_002_verifySSNPlaceholderText() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to: " + ConfigReader.getProperty("url"));

        RegistrationPage registrationPage = new RegistrationPage();

        try {

            String placeholder = registrationPage.ssnField().getAttribute("placeholder");

            String expectedPlaceholder = "123-45-6789";

            Assert.assertEquals(placeholder, expectedPlaceholder, "Placeholder text does not match the expected value!");

            ExtentReportManager.log(Status.PASS, "Placeholder text verified successfully: " + placeholder);

        } catch (AssertionError e) {
            ExtentReportManager.log(Status.FAIL, "Assertion failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_002_Placeholder_Failure");

            throw e;
        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Unexpected error: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_002_Exception");

            throw e;
        }

    }

    @Description("TC_003 - Verify SSN field is marked as required")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_003_verifySSNFieldIsRequired() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to: " + ConfigReader.getProperty("url"));

        RegistrationPage registrationPage = new RegistrationPage();

        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            // Leave SSN field empty on purpose
            registrationPage
                    .enterFirstName("John")
                    .enterLastName("Doe")
                    .selectGenderFemale()
                    .selectJob("tester")
                    .uploadCV(path)
                    .enterUsername("trialUser456")
                    .enterEmail("trialuser2@example.com")
                    .enterPassword("StrongPass123!")
                    .clickRegister();

            // Check browser validation message
            String validationMessage = registrationPage.ssnField().getAttribute("validationMessage");

            if (validationMessage != null && !validationMessage.isEmpty()) {
                ExtentReportManager.log(Status.PASS, "SSN field is required. Validation message displayed: " + validationMessage);
            } else {
                ExtentReportManager.log(Status.FAIL, "No validation message appeared for missing SSN.");
                CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_003_NoValidation");
            }

        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Test failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_003_Failure");
            throw e;
        }
    }

    @Description("TC_004 Verify browser validation prevents submission if SSN format is incorrect")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_004_invalidSSNFormat() {

        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to: " + ConfigReader.getProperty("url"));

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123456789") //  Invalid SSN
                    .enterFirstName("Trial")
                    .enterLastName("User")
                    .selectGenderFemale()
                    .selectJob("developer")
                    .uploadCV(path)
                    .enterUsername("invalidSSNUser")
                    .enterEmail("invalidssn@example.com")
                    .enterPassword("StrongPass123!")
                    .clickRegister();

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            boolean validationShown = registrationPage.isValidationErrorDisplayed();

            if (validationShown) {
                ExtentReportManager.log(Status.PASS, "Browser validation prevented submission for invalid SSN format ");
            } else {
                ExtentReportManager.log(Status.FAIL, "Invalid SSN format was accepted ");
                String ssPath = CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_004_invalidSSNFormat");
                ExtentReportManager.getTest().addScreenCaptureFromPath(ssPath);
            }

        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Test crashed: " + e.getMessage());
            throw e;
        }
    }


    @Description("TC_005 Verify only numeric digits and hyphens are accepted in SSN field")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void test_005_nonNumericCharacters() {

        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to: " + ConfigReader.getProperty("url"));

        RegistrationPage registrationPage = new RegistrationPage();

        try {
            registrationPage.enterSSN("ABC-12-3@89"); // Invalid characters
            String enteredValue = registrationPage.getSSNFieldValue();
            registrationPage.clickRegister();

            if (enteredValue.matches("[0-9-]*")) {
                ExtentReportManager.log(Status.FAIL, "Field accepted non-numeric characters! ");
                String ssPath = CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_005_nonNumericCharacters");
                ExtentReportManager.getTest().addScreenCaptureFromPath(ssPath);
            } else {
                ExtentReportManager.log(Status.PASS, "Non-numeric characters were not accepted. ");
            }

        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Test crashed: " + e.getMessage());
            throw e;
        }
    }


    // ===================================== User Stroy 8 =============================================

    @Description("TC_006 - Verify password must be at least 8 characters long")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_006_passwordTooShort() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to Registration Page");

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789")
                    .enterFirstName("John")
                    .enterLastName("Doe")
                    .selectGenderFemale()
                    .selectJob("tester")
                    .uploadCV(path)
                    .enterUsername("shortPassUser")
                    .enterEmail("shortpass@example.com")
                    .enterPassword("Abc123") // Too short
                    .clickRegister();

            String validationMsg = registrationPage.passwordField().getAttribute("validationMessage");
            Assert.assertTrue(validationMsg.contains("8"), "Password length validation message not displayed!");
            ExtentReportManager.log(Status.PASS, "Password length validation verified successfully.");

        } catch (AssertionError e) {
            ExtentReportManager.log(Status.FAIL, "Assertion failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_006_passwordTooShort");
            throw e;
        }
    }

    @Description("TC_007 - Verify password must contain at least one uppercase letter")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_007_passwordUppercaseRequired() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to Registration Page");

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789")
                    .enterFirstName("Jane")
                    .enterLastName("Smith")
                    .selectGenderFemale()
                    .selectJob("developer")
                    .uploadCV(path)
                    .enterUsername("noUppercaseUser")
                    .enterEmail("noUpper@example.com")
                    .enterPassword("password123") // no uppercase
                    .clickRegister();

            // Switch to alert and get its text
            String alertText = Driver.getDriver().switchTo().alert().getText();

            Assert.assertEquals(
                    alertText,
                    "Password must contain at least 8 characters including at least one uppercase letter, one lowercase letter, and one digit."
            );

        } catch (AssertionError e) {
            ExtentReportManager.log(Status.FAIL, "Assertion failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_007_passwordUppercaseRequired");
            throw e;
        }
    }

    @Description("TC_008 - Verify password must contain at least one lowercase letter")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_008_passwordLowercaseRequired() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to Registration Page");

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789")
                    .enterFirstName("Jane")
                    .enterLastName("Smith")
                    .selectGenderFemale()
                    .selectJob("developer")
                    .uploadCV(path)
                    .enterUsername("noUppercaseUser")
                    .enterEmail("noUpper@example.com")
                    .enterPassword("PASSWORD123") // no lowercase
                    .clickRegister();

            // Switch to alert and get its text
            String alertText = Driver.getDriver().switchTo().alert().getText();

            Assert.assertEquals(
                    alertText,
                    "Password must contain at least 8 characters including at least one uppercase letter, one lowercase letter, and one digit."
            );

        } catch (AssertionError e) {
            ExtentReportManager.log(Status.FAIL, "Assertion failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_007_passwordUppercaseRequired");
            throw e;
        }
    }

    @Description("TC_009 - Verify password must contain at least one digit")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void test_009_passwordDigitRequired() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to Registration Page");

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789")
                    .enterFirstName("Jane")
                    .enterLastName("Smith")
                    .selectGenderFemale()
                    .selectJob("developer")
                    .uploadCV(path)
                    .enterUsername("noUppercaseUser")
                    .enterEmail("noUpper@example.com")
                    .enterPassword("Password") // no digits
                    .clickRegister();

            // Switch to alert and get its text
            String alertText = Driver.getDriver().switchTo().alert().getText();

            Assert.assertEquals(
                    alertText,
                    "Password must contain at least 8 characters including at least one uppercase letter, one lowercase letter, and one digit."
            );

        } catch (AssertionError e) {
            ExtentReportManager.log(Status.FAIL, "Assertion failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_007_passwordUppercaseRequired");
            throw e;
        }
    }

    @Description("TC_010 - Verify form submission succeeds when password meets all requirements")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void test_010_passwordValidSubmission() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ExtentReportManager.log(Status.INFO, "Navigated to Registration Page");

        RegistrationPage registrationPage = new RegistrationPage();
        String path = Path.of(System.getProperty("user.home"), "Downloads", "cv.pdf").toString();

        try {
            registrationPage
                    .enterSSN("123-45-6789")
                    .enterFirstName("Fatima")
                    .enterLastName("Ahmad")
                    .selectGenderFemale()
                    .selectJob("tester")
                    .uploadCV(path)
                    .enterUsername("validPasswordUser")
                    .enterEmail("validpass@example.com")
                    .enterPassword("Password123") // meets all criteria
                    .clickRegister();

            String alertText = Driver.getDriver().switchTo().alert().getText();
            Assert.assertEquals(alertText, "Form submitted!", "Form not submitted successfully!");
            ExtentReportManager.log(Status.PASS, "Form submitted successfully with valid password.");

        } catch (Exception e) {
            ExtentReportManager.log(Status.FAIL, "Test failed: " + e.getMessage());
            CaptureScreenshot.takeScreenshot(Driver.getDriver(), "test_010_passwordValidSubmission");
            throw e;
        }
    }


}




