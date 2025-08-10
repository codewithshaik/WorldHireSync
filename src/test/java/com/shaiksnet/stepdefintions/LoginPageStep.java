package com.shaiksnet.stepdefintions;

import com.shaiksnet.pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginPageStep {


    private final LoginPage LoginPage = new LoginPage(Hooks.getDriver());

    @Then("the user logs into naukri.com")
    public void the_user_logs_into_naukri_com() {
        LoginPage.userLoginIntonaukri();
    }

    @And("the user login into flowCv")
    public void theUserLoginIntoFlowCv() {
        LoginPage.userLoginIntoFlowCv();
    }

    @Given("the user logs into LinkedIn.com")
    public void theUserLogsIntoLinkedInCom() {
        LoginPage.userLoginIntoLinkedIn();
    }

    @Given("the user get the international job portal links")
    public void theUserGetTheInternationalJobPortalLinks() {
        
    }

    @Given("the user login to indeed.com")
    public void theUserLoginToIndeedCom() {
        
    }

    @Given("the user login to dice.com")
    public void theUserLoginToDiceCom() {
        
    }

    @Given("the user login to topal.com")
    public void theUserLoginToTopalCom() {
        
    }

    @Given("the user login to arc.dev")
    public void theUserLoginToArcDev() {
    }
}
