Feature: Free CRM login feature

Scenario Outline: Free CRM login Test Scenario

  Given user is already on login page
  When user enters "<username>" and "<password>"
  And user clicks on the login button
  Then user is on home page

Examples:
  | username                | password      |
  | vikramviki267@gmail.com | Dhanshika@18  |
  | Vikramqa26@gmail.com    | Vikram@26     |
