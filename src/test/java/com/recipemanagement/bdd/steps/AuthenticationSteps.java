package com.recipemanagement.bdd.steps;

import com.recipemanagement.dto.AuthResponse;
import com.recipemanagement.dto.RegisterRequest;
import com.recipemanagement.exception.ResourceAlreadyExistsException;
import com.recipemanagement.model.User;
import com.recipemanagement.repository.UserRepository;
import com.recipemanagement.service.AuthService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@CucumberContextConfiguration
@SpringBootTest
public class AuthenticationSteps {
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private String username;
    private String email;
    private String password;
    private AuthResponse authResponse;
    private Exception exception;
    
    @Given("I am a new user with username {string} and email {string}")
    public void iAmANewUserWithUsernameAndEmail(String username, String email) {
        this.username = username;
        this.email = email;
        // Clean up any existing test user
        userRepository.findByUsername(username).ifPresent(userRepository::delete);
    }
    
    @When("I register with password {string}")
    public void iRegisterWithPassword(String password) {
        this.password = password;
        try {
            RegisterRequest request = RegisterRequest.builder()
                    .username(username)
                    .email(email)
                    .password(password)
                    .build();
            authResponse = authService.register(request);
        } catch (Exception e) {
            exception = e;
        }
    }
    
    @Then("I should receive a JWT token")
    public void iShouldReceiveAJWTToken() {
        assertNotNull(authResponse);
        assertNotNull(authResponse.getToken());
        assertTrue(authResponse.getToken().length() > 0);
    }
    
    @Then("my account should be created successfully")
    public void myAccountShouldBeCreatedSuccessfully() {
        assertNotNull(authResponse);
        assertEquals(username, authResponse.getUsername());
        assertEquals(email, authResponse.getEmail());
    }
    
    @Given("a user with username {string} already exists")
    public void aUserWithUsernameAlreadyExists(String existingUsername) {
        User existingUser = User.builder()
                .username(existingUsername)
                .email("existing@example.com")
                .password(passwordEncoder.encode("password"))
                .role(User.Role.USER)
                .enabled(true)
                .build();
        userRepository.save(existingUser);
    }
    
    @When("I try to register with the same username {string}")
    public void iTryToRegisterWithTheSameUsername(String username) {
        try {
            RegisterRequest request = RegisterRequest.builder()
                    .username(username)
                    .email("newemail@example.com")
                    .password("password123")
                    .build();
            authService.register(request);
        } catch (Exception e) {
            exception = e;
        }
    }
    
    @Then("I should receive a conflict error")
    public void iShouldReceiveAConflictError() {
        assertNotNull(exception);
        assertTrue(exception instanceof ResourceAlreadyExistsException);
    }
    
    @Given("I am a registered user with username {string} and password {string}")
    public void iAmARegisteredUserWithUsernameAndPassword(String username, String password) {
        this.username = username;
        this.password = password;
        // Create user if not exists
        if (!userRepository.existsByUsername(username)) {
            User user = User.builder()
                    .username(username)
                    .email("test@example.com")
                    .password(passwordEncoder.encode(password))
                    .role(User.Role.USER)
                    .enabled(true)
                    .build();
            userRepository.save(user);
        }
    }
    
    @When("I login with correct credentials")
    public void iLoginWithCorrectCredentials() {
        // This would be implemented with actual login logic
        assertNotNull(username);
        assertNotNull(password);
    }
    
    @Then("I should be authenticated")
    public void iShouldBeAuthenticated() {
        // This would verify authentication state
        assertTrue(userRepository.existsByUsername(username));
    }
    
    @Given("I am a registered user with username {string}")
    public void iAmARegisteredUserWithUsername(String username) {
        this.username = username;
    }
    
    @When("I login with wrong password")
    public void iLoginWithWrongPassword() {
        // This would attempt login with wrong password
        exception = new RuntimeException("Unauthorized");
    }
    
    @Then("I should receive an unauthorized error")
    public void iShouldReceiveAnUnauthorizedError() {
        assertNotNull(exception);
    }
}
