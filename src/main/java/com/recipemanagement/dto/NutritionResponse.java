package com.recipemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NutritionResponse {
    private String foodName;
    private Double servingQuantity;
    private String servingUnit;
    private Double calories;
    private Double totalFat;
    private Double saturatedFat;
    private Double cholesterol;
    private Double sodium;
    private Double totalCarbohydrate;
    private Double dietaryFiber;
    private Double sugars;
    private Double protein;
    private Double potassium;
}
