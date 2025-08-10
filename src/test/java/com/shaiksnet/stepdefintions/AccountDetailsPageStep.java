package com.shaiksnet.stepdefintions;

import com.shaiksnet.pages.AccountDetailsPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AccountDetailsPageStep {
    private final AccountDetailsPage accountDetailsPage = new AccountDetailsPage(Hooks.getDriver());

    @When("the user update naukri keywords")
    public void theUserUpdateNaukriKeywords() {
        accountDetailsPage.theUserUpdateNaukriKeywords();
    }

    @When("the user updates naukri resume")
    public void theUserUpdatesNaukriResume() {

    }

    @When("the user updates naukri profile")
    public void theUserUpdatesNaukriProfile() {

    }

    @When("the user updates naukri job preferences")
    public void theUserUpdatesNaukriJobPreferences() {

    }

    @When("the user updates naukri job alerts")
    public void theUserUpdatesNaukriJobAlerts() {

    }

    @When("the user updates naukri job applications")
    public void theUserUpdatesNaukriJobApplications() {

    }

    @When("the user apply for jobs in naukri")
    public void theuserapplyforjobsinnaukri() {
        accountDetailsPage.theuserapplyforjobsinnaukri();

    }

    @Then("the user should see the updated naukri profile")
    public void theUserShouldSeeTheUpdatedNaukriProfile() {
        accountDetailsPage.theUserShouldSeeTheUpdatedNaukriProfile();
    }

    @And("user update the resume and download")
    public void userUpdateTheResumeAndDownload() {
        
    }

    @Then("user uploads the resume to naukri profile")
    public void userUploadsTheResumeToNaukriProfile() {
        accountDetailsPage.userUploadsTheResumeToNaukriProfile();
    }

    @Then("the user visit the git hub and linkedIn")
    public void theUserVisitTheGitHubAndLinkedIn() {
        accountDetailsPage.userMakeAVisitInGitAndLinkedIn();
    }


    @When("the user search for SDET people")
    public void theUserSearchForSDETPeople() {
        accountDetailsPage.theUserSearchForSDETPeople();
    }

    @And("the user send connect to random people")
    public void theUserSendConnectToRandomPeople() {
        accountDetailsPage.theUserSendConnectToRandomPeople();

    }

    @And("the user like random posts")
    public void theUserLikeRandomPosts() {
        accountDetailsPage.theUserLikeRandomPosts();

    }

    @Then("the user logged out of LinkedIn.com")
    public void theUserLoggedOutOfLinkedInCom() {
    }

    @And("the user update profile on indeed.com")
    public void theUserUpdateProfileOnIndeedCom() {
        
    }

    @Then("the user logged out of indeed.com")
    public void theUserLoggedOutOfIndeedCom() {
        
    }

    @And("the user update profile on dice.com")
    public void theUserUpdateProfileOnDiceCom() {
        
    }

    @And("the user update profile on topal.com")
    public void theUserUpdateProfileOnTopalCom() {
        
    }

    @And("the user update profile on arc.dev")
    public void theUserUpdateProfileOnArcDev() {
        
    }

    @Then("the user logged out of dice.com")
    public void theUserLoggedOutOfDiceCom() {
        
    }

    @Then("the user logged out of topal.com")
    public void theUserLoggedOutOfTopalCom() {
        
    }

    @Then("the user logged out of arc.dev")
    public void theUserLoggedOutOfArcDev() {
    }
}
