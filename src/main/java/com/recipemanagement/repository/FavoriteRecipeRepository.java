package com.recipemanagement.repository;

import com.recipemanagement.model.FavoriteRecipe;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRecipeRepository extends MongoRepository<FavoriteRecipe, String> {
    List<FavoriteRecipe> findByUserId(String userId);
    Optional<FavoriteRecipe> findByUserIdAndRecipeId(String userId, String recipeId);
    boolean existsByUserIdAndRecipeId(String userId, String recipeId);
    void deleteByUserIdAndRecipeId(String userId, String recipeId);
}
