package com.recipemanagement.service;

import com.recipemanagement.dto.RecipeRequest;
import com.recipemanagement.exception.ResourceNotFoundException;
import com.recipemanagement.model.Ingredient;
import com.recipemanagement.model.Recipe;
import com.recipemanagement.model.User;
import com.recipemanagement.repository.IngredientRepository;
import com.recipemanagement.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecipeService {
    
    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }
    
    public Recipe getRecipeById(String id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recipe not found with id: " + id));
    }
    
    public Recipe createRecipe(RecipeRequest request) {
        String userId = getCurrentUserId();
        log.info("Creating recipe for user: {}", userId);
        
        List<Recipe.RecipeIngredient> recipeIngredients = request.getIngredients().stream()
                .map(dto -> Recipe.RecipeIngredient.builder()
                        .name(dto.getName())
                        .quantity(dto.getQuantity())
                        .unit(dto.getUnit())
                        .build())
                .collect(Collectors.toList());
        
        Recipe recipe = Recipe.builder()
                .name(request.getName())
                .description(request.getDescription())
                .ingredients(recipeIngredients)
                .instructions(request.getInstructions())
                .prepTimeMinutes(request.getPrepTimeMinutes())
                .cookTimeMinutes(request.getCookTimeMinutes())
                .servings(request.getServings())
                .cuisine(request.getCuisine())
                .difficulty(request.getDifficulty())
                .tags(request.getTags())
                .imageUrl(request.getImageUrl())
                .createdBy(userId)
                .build();
        
        return recipeRepository.save(recipe);
    }
    
    public Recipe updateRecipe(String id, RecipeRequest request) {
        Recipe recipe = getRecipeById(id);
        String userId = getCurrentUserId();
        
        if (!recipe.getCreatedBy().equals(userId)) {
            throw new ResourceNotFoundException("Recipe not found");
        }
        
        List<Recipe.RecipeIngredient> recipeIngredients = request.getIngredients().stream()
                .map(dto -> Recipe.RecipeIngredient.builder()
                        .name(dto.getName())
                        .quantity(dto.getQuantity())
                        .unit(dto.getUnit())
                        .build())
                .collect(Collectors.toList());
        
        recipe.setName(request.getName());
        recipe.setDescription(request.getDescription());
        recipe.setIngredients(recipeIngredients);
        recipe.setInstructions(request.getInstructions());
        recipe.setPrepTimeMinutes(request.getPrepTimeMinutes());
        recipe.setCookTimeMinutes(request.getCookTimeMinutes());
        recipe.setServings(request.getServings());
        recipe.setCuisine(request.getCuisine());
        recipe.setDifficulty(request.getDifficulty());
        recipe.setTags(request.getTags());
        recipe.setImageUrl(request.getImageUrl());
        
        return recipeRepository.save(recipe);
    }
    
    public void deleteRecipe(String id) {
        Recipe recipe = getRecipeById(id);
        String userId = getCurrentUserId();
        
        if (!recipe.getCreatedBy().equals(userId)) {
            throw new ResourceNotFoundException("Recipe not found");
        }
        
        recipeRepository.delete(recipe);
        log.info("Deleted recipe: {}", id);
    }
    
    public List<Recipe> searchRecipes(String keyword) {
        return recipeRepository.searchByName(keyword);
    }
    
    public List<Recipe> getRecipesByAvailableIngredients() {
        String userId = getCurrentUserId();
        List<Ingredient> userIngredients = ingredientRepository.findByUserId(userId);
        
        Set<String> availableIngredientNames = userIngredients.stream()
                .map(i -> i.getName().toLowerCase())
                .collect(Collectors.toSet());
        
        List<Recipe> allRecipes = recipeRepository.findAll();
        
        return allRecipes.stream()
                .filter(recipe -> {
                    long matchingIngredients = recipe.getIngredients().stream()
                            .filter(ri -> availableIngredientNames.contains(ri.getName().toLowerCase()))
                            .count();
                    return matchingIngredients >= recipe.getIngredients().size() * 0.7; // 70% match
                })
                .collect(Collectors.toList());
    }
    
    public List<Recipe> getMyRecipes() {
        String userId = getCurrentUserId();
        return recipeRepository.findByCreatedBy(userId);
    }
    
    private String getCurrentUserId() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user.getId();
    }
}
