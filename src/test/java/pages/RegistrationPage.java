package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utilities.Driver;

public class RegistrationPage extends BasePage {

    By ssnBy = By.id("ssn");
    By firstnameBy = By.id("firstName");
    By lastNameBy = By.id("lastName");
    By genderFemaleBy = By.xpath("//label[@for='female']");
    By jobTesterBy = By.xpath("//select[@id='job']");
    By cvBy = By.id("cv");
    By usernameBy = By.id("username");
    By emailBy = By.id("email");
    By passwordBy = By.id("password");
    By submitBy = By.xpath("//button[@type='submit']");


    public WebElement ssnField() { return safeFindElement(ssnBy);}
    public WebElement firstNameField(){
        return safeFindElement(firstnameBy);
    }
    public WebElement lastNameField(){
        return safeFindElement(lastNameBy);
    }
    public WebElement genderFemaleRadio() { return safeFindElement(genderFemaleBy);}
    public WebElement jobDropdown() { return safeFindElement(jobTesterBy);}
    public WebElement cvUploadField() { return safeFindElement(cvBy);}
    public WebElement usernameField() {return safeFindElement(usernameBy);}
    public WebElement emailField() {return safeFindElement(emailBy);}
    public WebElement passwordField() {return safeFindElement(passwordBy);}
    public WebElement submitButton() {return safeFindElement(submitBy);}



    public RegistrationPage enterSSN(String ssn) {
        safeSendKeys(ssnField(), ssn);
        return this;
    }

    public RegistrationPage enterFirstName(String firstName){
        safeSendKeys(firstNameField(),firstName);
        return this;
    }

    public RegistrationPage enterLastName(String lastName){
        safeSendKeys(lastNameField(),lastName);
        return this;
    }

    public RegistrationPage selectGenderFemale() {
        safeClick(genderFemaleRadio());
        return this;
    }


    public RegistrationPage selectJob(String jobValue) {
        WebElement jobElement = jobDropdown();
        waitForElementToBeVisible(jobElement);
        Select select = new Select(jobElement);
        select.selectByValue(jobValue);
        return this;
    }

    public RegistrationPage uploadCV(String filePath) {
        // Upload PDF file (absolute path)
        safeSendKeys(cvUploadField(), filePath);

        return this;
    }

    public RegistrationPage enterUsername(String username) {
        safeSendKeys(usernameField(), username);
        return this;
    }

    public RegistrationPage enterEmail(String email) {
        safeSendKeys(emailField(), email);
        return this;
    }

    public RegistrationPage enterPassword(String password) {
        safeSendKeys(passwordField(), password);
        return this;
    }

    public RegistrationPage clickRegister() {
        safeClick(submitButton());
        return this;
    }

    public boolean isValidationErrorDisplayed() {
        try {
            WebElement ssnField = Driver.getDriver().findElement(By.id("ssn"));

            String validationMessage = ssnField.getAttribute("validationMessage");
            System.out.println("Validation message: " + validationMessage);
            return validationMessage != null && !validationMessage.isEmpty();
        } catch (Exception e) {
            System.out.println("Could not read validation message: " + e.getMessage());
            return false;
        }
    }

    public String getSSNFieldValue() {
        WebElement ssnField = Driver.getDriver().findElement(By.id("ssn"));
        return ssnField.getAttribute("value");
    }


}
