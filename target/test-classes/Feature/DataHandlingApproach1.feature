Feature: NC Login

Scenario: NC Login With Datatable
Given open nc login in firefox browser using url
When enter Email data in email
|admin@yourstore.com|
When enter Pws data in password
|admin|
When click on login button
Then verify login is success or not




  Scenario: Validate NC Login With Data
    Given open Login page with valid url
    When enter valid "admin@yourstore.com" into email field
    When enter valid "<admin>" into pws field
    When click on nc login button for do login
    Then verify login is success or not

  Scenario Outline: Retesst on NC Login
    Given open nopCoomerce login page with valid url
    When enter valid "<Email>" data in email
    When enter valid "<Password> dta in password
    When click on nclogin button for login purpose
    Then verify login is success or not

    Examples:
      | Email                | Password   |
      | admin@yourstore.com  | admin      |
      | test@yourstore.com   | test       |
      | Radhaa@yourstore.com | krishna143 |
