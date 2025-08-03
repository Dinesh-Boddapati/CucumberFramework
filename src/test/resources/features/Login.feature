Feature: Login user
  Scenario:User is able to login with valid credentials

    Given user is on the login page
    When user enters valid username in the username field
    And user enters valid password in the password field
    When user clicks on the login button
    Then user is logged in successfully


  Scenario:User is unable to login with invalid credentials

    Given user is on the login page
    When user enters invalid username in the username field
    And user enters invalid password in the password field
    When user clicks on the login button
    Then user is not logged in to the application
