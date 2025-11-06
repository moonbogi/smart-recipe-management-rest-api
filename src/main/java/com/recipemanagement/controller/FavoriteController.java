package com.recipemanagement.controller;

import com.recipemanagement.model.FavoriteRecipe;
import com.recipemanagement.model.Recipe;
import com.recipemanagement.service.FavoriteRecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {
    
    private final FavoriteRecipeService favoriteRecipeService;
    
    @GetMapping
    public ResponseEntity<List<Recipe>> getFavoriteRecipes() {
        return ResponseEntity.ok(favoriteRecipeService.getFavoriteRecipes());
    }
    
    @PostMapping("/{recipeId}")
    public ResponseEntity<FavoriteRecipe> addFavoriteRecipe(@PathVariable String recipeId) {
        FavoriteRecipe favorite = favoriteRecipeService.addFavoriteRecipe(recipeId);
        return new ResponseEntity<>(favorite, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/{recipeId}")
    public ResponseEntity<Void> removeFavoriteRecipe(@PathVariable String recipeId) {
        favoriteRecipeService.removeFavoriteRecipe(recipeId);
        return ResponseEntity.noContent().build();
    }
}
