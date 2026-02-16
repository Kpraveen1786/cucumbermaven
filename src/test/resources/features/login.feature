Feature: OrangeHRM Login

Scenario: Valid Login
  Given User is on login page
  When User enters username "Admin" and password "admin123"
  And Clicks on login button
  Then User should navigate to dashboard
