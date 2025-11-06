package com.recipemanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "favorite_recipes")
public class FavoriteRecipe {
    
    @Id
    private String id;
    
    private String userId;
    private String recipeId;
    
    @CreatedDate
    private LocalDateTime createdAt;
}
