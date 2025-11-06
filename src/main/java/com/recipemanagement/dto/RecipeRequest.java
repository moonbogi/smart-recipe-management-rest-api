package com.recipemanagement.dto;

import com.recipemanagement.model.Recipe;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecipeRequest {
    
    @NotBlank(message = "Recipe name is required")
    private String name;
    
    private String description;
    
    @NotEmpty(message = "At least one ingredient is required")
    private List<IngredientDto> ingredients;
    
    @NotEmpty(message = "At least one instruction is required")
    private List<String> instructions;
    
    @NotNull(message = "Prep time is required")
    @Min(value = 0, message = "Prep time must be positive")
    private Integer prepTimeMinutes;
    
    @NotNull(message = "Cook time is required")
    @Min(value = 0, message = "Cook time must be positive")
    private Integer cookTimeMinutes;
    
    @NotNull(message = "Servings is required")
    @Min(value = 1, message = "Servings must be at least 1")
    private Integer servings;
    
    private String cuisine;
    private Recipe.DifficultyLevel difficulty;
    private List<String> tags;
    private String imageUrl;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IngredientDto {
        @NotBlank(message = "Ingredient name is required")
        private String name;
        
        @NotNull(message = "Quantity is required")
        private Double quantity;
        
        @NotBlank(message = "Unit is required")
        private String unit;
    }
}
