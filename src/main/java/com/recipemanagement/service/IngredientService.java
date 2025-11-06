package com.recipemanagement.service;

import com.recipemanagement.dto.IngredientRequest;
import com.recipemanagement.exception.ResourceNotFoundException;
import com.recipemanagement.model.Ingredient;
import com.recipemanagement.model.User;
import com.recipemanagement.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class IngredientService {
    
    private final IngredientRepository ingredientRepository;
    
    public List<Ingredient> getAllIngredients() {
        String userId = getCurrentUserId();
        return ingredientRepository.findByUserId(userId);
    }
    
    public Ingredient getIngredientById(String id) {
        String userId = getCurrentUserId();
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingredient not found with id: " + id));
        
        if (!ingredient.getUserId().equals(userId)) {
            throw new ResourceNotFoundException("Ingredient not found");
        }
        
        return ingredient;
    }
    
    public Ingredient createIngredient(IngredientRequest request) {
        String userId = getCurrentUserId();
        log.info("Creating ingredient for user: {}", userId);
        
        Ingredient ingredient = Ingredient.builder()
                .userId(userId)
                .name(request.getName())
                .quantity(request.getQuantity())
                .unit(request.getUnit())
                .expiryDate(request.getExpiryDate())
                .category(request.getCategory())
                .build();
        
        return ingredientRepository.save(ingredient);
    }
    
    public Ingredient updateIngredient(String id, IngredientRequest request) {
        String userId = getCurrentUserId();
        Ingredient ingredient = getIngredientById(id);
        
        ingredient.setName(request.getName());
        ingredient.setQuantity(request.getQuantity());
        ingredient.setUnit(request.getUnit());
        ingredient.setExpiryDate(request.getExpiryDate());
        ingredient.setCategory(request.getCategory());
        
        return ingredientRepository.save(ingredient);
    }
    
    @Transactional
    public void deleteIngredient(String id) {
        String userId = getCurrentUserId();
        getIngredientById(id); // Verify ownership
        ingredientRepository.deleteByUserIdAndId(userId, id);
        log.info("Deleted ingredient: {}", id);
    }
    
    public List<Ingredient> getExpiringIngredients() {
        String userId = getCurrentUserId();
        LocalDate expiryThreshold = LocalDate.now().plusDays(7);
        return ingredientRepository.findByUserIdAndExpiryDateBefore(userId, expiryThreshold);
    }
    
    public List<Ingredient> getIngredientsByCategory(String category) {
        String userId = getCurrentUserId();
        return ingredientRepository.findByUserIdAndCategory(userId, category);
    }
    
    private String getCurrentUserId() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user.getId();
    }
}
