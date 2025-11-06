Feature: User Authentication
  As a user
  I want to register and login to the system
  So that I can access recipe management features

  Scenario: Successful user registration
    Given I am a new user with username "testuser" and email "test@example.com"
    When I register with password "password123"
    Then I should receive a JWT token
    And my account should be created successfully

  Scenario: Register with existing username
    Given a user with username "existinguser" already exists
    When I try to register with the same username "existinguser"
    Then I should receive a conflict error

  Scenario: Successful user login
    Given I am a registered user with username "testuser" and password "password123"
    When I login with correct credentials
    Then I should receive a JWT token
    And I should be authenticated

  Scenario: Failed login with wrong password
    Given I am a registered user with username "testuser"
    When I login with wrong password
    Then I should receive an unauthorized error
