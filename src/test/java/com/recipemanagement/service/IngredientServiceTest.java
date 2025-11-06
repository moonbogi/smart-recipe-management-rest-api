package com.recipemanagement.service;

import com.recipemanagement.dto.IngredientRequest;
import com.recipemanagement.exception.ResourceNotFoundException;
import com.recipemanagement.model.Ingredient;
import com.recipemanagement.model.User;
import com.recipemanagement.repository.IngredientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IngredientServiceTest {
    
    @Mock
    private IngredientRepository ingredientRepository;
    
    @Mock
    private SecurityContext securityContext;
    
    @Mock
    private Authentication authentication;
    
    @InjectMocks
    private IngredientService ingredientService;
    
    private User user;
    private Ingredient ingredient;
    private IngredientRequest ingredientRequest;
    
    @BeforeEach
    void setUp() {
        user = User.builder()
                .id("user123")
                .username("testuser")
                .email("test@example.com")
                .build();
        
        ingredient = Ingredient.builder()
                .id("ing123")
                .userId("user123")
                .name("Tomato")
                .quantity(5.0)
                .unit("pieces")
                .category("Vegetable")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();
        
        ingredientRequest = IngredientRequest.builder()
                .name("Tomato")
                .quantity(5.0)
                .unit("pieces")
                .category("Vegetable")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();
        
        when(authentication.getPrincipal()).thenReturn(user);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
    }
    
    @Test
    void getAllIngredients_ShouldReturnIngredientsList() {
        // Arrange
        List<Ingredient> ingredients = Arrays.asList(ingredient);
        when(ingredientRepository.findByUserId(anyString())).thenReturn(ingredients);
        
        // Act
        List<Ingredient> result = ingredientService.getAllIngredients();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Tomato", result.get(0).getName());
        verify(ingredientRepository).findByUserId("user123");
    }
    
    @Test
    void getIngredientById_ShouldReturnIngredient_WhenExists() {
        // Arrange
        when(ingredientRepository.findById(anyString())).thenReturn(Optional.of(ingredient));
        
        // Act
        Ingredient result = ingredientService.getIngredientById("ing123");
        
        // Assert
        assertNotNull(result);
        assertEquals("Tomato", result.getName());
        verify(ingredientRepository).findById("ing123");
    }
    
    @Test
    void getIngredientById_ShouldThrowException_WhenNotFound() {
        // Arrange
        when(ingredientRepository.findById(anyString())).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> 
            ingredientService.getIngredientById("nonexistent")
        );
    }
    
    @Test
    void createIngredient_ShouldSaveAndReturnIngredient() {
        // Arrange
        when(ingredientRepository.save(any(Ingredient.class))).thenReturn(ingredient);
        
        // Act
        Ingredient result = ingredientService.createIngredient(ingredientRequest);
        
        // Assert
        assertNotNull(result);
        assertEquals("Tomato", result.getName());
        verify(ingredientRepository).save(any(Ingredient.class));
    }
    
    @Test
    void updateIngredient_ShouldUpdateAndReturnIngredient() {
        // Arrange
        when(ingredientRepository.findById(anyString())).thenReturn(Optional.of(ingredient));
        when(ingredientRepository.save(any(Ingredient.class))).thenReturn(ingredient);
        
        IngredientRequest updateRequest = IngredientRequest.builder()
                .name("Updated Tomato")
                .quantity(10.0)
                .unit("pieces")
                .category("Vegetable")
                .build();
        
        // Act
        Ingredient result = ingredientService.updateIngredient("ing123", updateRequest);
        
        // Assert
        assertNotNull(result);
        verify(ingredientRepository).save(any(Ingredient.class));
    }
    
    @Test
    void deleteIngredient_ShouldDeleteIngredient() {
        // Arrange
        when(ingredientRepository.findById(anyString())).thenReturn(Optional.of(ingredient));
        
        // Act
        ingredientService.deleteIngredient("ing123");
        
        // Assert
        verify(ingredientRepository).deleteByUserIdAndId("user123", "ing123");
    }
}
