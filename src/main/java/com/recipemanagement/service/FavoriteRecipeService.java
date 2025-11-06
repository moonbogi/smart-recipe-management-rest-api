package com.recipemanagement.service;

import com.recipemanagement.exception.ResourceAlreadyExistsException;
import com.recipemanagement.exception.ResourceNotFoundException;
import com.recipemanagement.model.FavoriteRecipe;
import com.recipemanagement.model.Recipe;
import com.recipemanagement.model.User;
import com.recipemanagement.repository.FavoriteRecipeRepository;
import com.recipemanagement.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class FavoriteRecipeService {
    
    private final FavoriteRecipeRepository favoriteRecipeRepository;
    private final RecipeRepository recipeRepository;
    
    public List<Recipe> getFavoriteRecipes() {
        String userId = getCurrentUserId();
        List<FavoriteRecipe> favorites = favoriteRecipeRepository.findByUserId(userId);
        
        return favorites.stream()
                .map(fav -> recipeRepository.findById(fav.getRecipeId()))
                .filter(opt -> opt.isPresent())
                .map(opt -> opt.get())
                .collect(Collectors.toList());
    }
    
    public FavoriteRecipe addFavoriteRecipe(String recipeId) {
        String userId = getCurrentUserId();
        
        // Verify recipe exists
        recipeRepository.findById(recipeId)
                .orElseThrow(() -> new ResourceNotFoundException("Recipe not found with id: " + recipeId));
        
        // Check if already favorited
        if (favoriteRecipeRepository.existsByUserIdAndRecipeId(userId, recipeId)) {
            throw new ResourceAlreadyExistsException("Recipe already in favorites");
        }
        
        FavoriteRecipe favorite = FavoriteRecipe.builder()
                .userId(userId)
                .recipeId(recipeId)
                .build();
        
        log.info("User {} added recipe {} to favorites", userId, recipeId);
        return favoriteRecipeRepository.save(favorite);
    }
    
    @Transactional
    public void removeFavoriteRecipe(String recipeId) {
        String userId = getCurrentUserId();
        
        if (!favoriteRecipeRepository.existsByUserIdAndRecipeId(userId, recipeId)) {
            throw new ResourceNotFoundException("Favorite recipe not found");
        }
        
        favoriteRecipeRepository.deleteByUserIdAndRecipeId(userId, recipeId);
        log.info("User {} removed recipe {} from favorites", userId, recipeId);
    }
    
    private String getCurrentUserId() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user.getId();
    }
}
