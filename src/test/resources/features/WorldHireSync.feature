@WorldHireSync
Feature: syncing your profile for global recruiters
  I want to use this template for syncing your profile for global recruiters

  Background:
    Given the user get the international job portal links

 @WorldHireSyncLogin
  Scenario: user logs into indeed and update profile
     Given the user login to indeed.com
     And the user update profile on indeed.com
     Then the user logged out of indeed.com

  Scenario: user logs into dice and update profile
    Given the user login to dice.com
    And the user update profile on dice.com
    Then the user logged out of dice.com

  Scenario: user logs into topal and update profile
    Given the user login to topal.com
    And the user update profile on topal.com
    Then the user logged out of topal.com

  Scenario: user logs into arc.dev and update profile
    Given the user login to arc.dev
    And the user update profile on arc.dev
    Then the user logged out of arc.dev



