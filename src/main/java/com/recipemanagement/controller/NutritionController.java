package com.recipemanagement.controller;

import com.recipemanagement.dto.NutritionResponse;
import com.recipemanagement.service.NutritionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nutrition")
@RequiredArgsConstructor
public class NutritionController {
    
    private final NutritionService nutritionService;
    
    @GetMapping
    public ResponseEntity<NutritionResponse> getNutritionInfo(@RequestParam String food) {
        return ResponseEntity.ok(nutritionService.getNutritionInfo(food));
    }
}
