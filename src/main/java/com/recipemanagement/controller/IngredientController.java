package com.recipemanagement.controller;

import com.recipemanagement.dto.IngredientRequest;
import com.recipemanagement.model.Ingredient;
import com.recipemanagement.service.IngredientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
@RequiredArgsConstructor
public class IngredientController {
    
    private final IngredientService ingredientService;
    
    @GetMapping
    public ResponseEntity<List<Ingredient>> getAllIngredients() {
        return ResponseEntity.ok(ingredientService.getAllIngredients());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> getIngredientById(@PathVariable String id) {
        return ResponseEntity.ok(ingredientService.getIngredientById(id));
    }
    
    @GetMapping("/expiring")
    public ResponseEntity<List<Ingredient>> getExpiringIngredients() {
        return ResponseEntity.ok(ingredientService.getExpiringIngredients());
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Ingredient>> getIngredientsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(ingredientService.getIngredientsByCategory(category));
    }
    
    @PostMapping
    public ResponseEntity<Ingredient> createIngredient(@Valid @RequestBody IngredientRequest request) {
        Ingredient ingredient = ingredientService.createIngredient(request);
        return new ResponseEntity<>(ingredient, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Ingredient> updateIngredient(
            @PathVariable String id,
            @Valid @RequestBody IngredientRequest request) {
        return ResponseEntity.ok(ingredientService.updateIngredient(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(@PathVariable String id) {
        ingredientService.deleteIngredient(id);
        return ResponseEntity.noContent().build();
    }
}
