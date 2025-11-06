package com.recipemanagement.service;

import com.recipemanagement.dto.NutritionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NutritionService {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${nutritionix.api.url}")
    private String nutritionixApiUrl;
    
    @Value("${nutritionix.app.id}")
    private String appId;
    
    @Value("${nutritionix.app.key}")
    private String appKey;
    
    public NutritionResponse getNutritionInfo(String foodName) {
        log.info("Fetching nutrition info for: {}", foodName);
        
        // Mock response for demonstration (replace with actual API call)
        if (appId.equals("your_app_id") || appKey.equals("your_app_key")) {
            return createMockNutritionResponse(foodName);
        }
        
        try {
            WebClient webClient = webClientBuilder
                    .baseUrl(nutritionixApiUrl)
                    .defaultHeader("x-app-id", appId)
                    .defaultHeader("x-app-key", appKey)
                    .defaultHeader("Content-Type", "application/json")
                    .build();
            
            Map<String, String> requestBody = Map.of("query", foodName);
            
            Mono<Map> response = webClient.post()
                    .uri("/natural/nutrients")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class);
            
            Map<String, Object> result = response.block();
            return parseNutritionixResponse(result);
            
        } catch (Exception e) {
            log.error("Error fetching nutrition data: {}", e.getMessage());
            return createMockNutritionResponse(foodName);
        }
    }
    
    private NutritionResponse parseNutritionixResponse(Map<String, Object> response) {
        // Parse actual Nutritionix API response
        // This is simplified - actual implementation would parse the complex response structure
        return NutritionResponse.builder()
                .foodName("Unknown")
                .calories(0.0)
                .protein(0.0)
                .totalCarbohydrate(0.0)
                .totalFat(0.0)
                .build();
    }
    
    private NutritionResponse createMockNutritionResponse(String foodName) {
        // Mock data for demonstration purposes
        return NutritionResponse.builder()
                .foodName(foodName)
                .servingQuantity(100.0)
                .servingUnit("g")
                .calories(150.0)
                .totalFat(5.0)
                .saturatedFat(1.5)
                .cholesterol(0.0)
                .sodium(200.0)
                .totalCarbohydrate(20.0)
                .dietaryFiber(3.0)
                .sugars(2.0)
                .protein(8.0)
                .potassium(300.0)
                .build();
    }
}
