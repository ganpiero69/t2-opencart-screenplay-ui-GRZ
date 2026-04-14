Feature: User Registration

 Scenario: Successful registration with valid data
    Given the user navigates to the register page
    When the user fills the form with first name "Ganpiero", last name "Reyes", email "202221989@cibertec.pe", phone "202221989" and password "Test@12345"
    And accepts the privacy policy
    And clicks on continue
    Then the user should see the message in register "Your Account Has Been Created!"
