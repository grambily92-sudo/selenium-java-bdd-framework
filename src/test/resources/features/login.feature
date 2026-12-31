Feature: Login

  Background:
    Given the user is on the login page

    @smoke
    Scenario: Valid user can login
      When the user logs in as "standard_user" with password "secret_sauce"
      Then the "Products" page is displayed

      @regression
      Scenario: Locked out user cannot log in
        When the user logs in as "locked_out_user" with password "secret_sauce"
        Then the error "this user has been locked out" is displayed

