Feature: Free CRM contact feature

Background:
  Given user is already on login page
  When user enters "vikramviki267@gmail.com" and "Dhanshika@18"
  And user clicks on the login button

Scenario Outline: Create new contact

  Given user is already on home page
  When user clicks the contact add icon
  Then create contact page should display
  When user enters contact details "<firstname>" "<lastname>" "<status>" "<day>" "<month>" "<year>"
  And user clicks on save button
  Then contact should be created successfully

Examples:
  | firstname | lastname | status  | day | month | year |
  | Vikram    | Kumar    | Active  | 10  | May   | 1998 |
  | Arun      | Raj      | New     | 15  | June  | 1995 |
