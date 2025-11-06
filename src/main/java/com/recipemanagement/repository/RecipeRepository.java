package com.recipemanagement.repository;

import com.recipemanagement.model.Recipe;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends MongoRepository<Recipe, String> {
    List<Recipe> findByCreatedBy(String userId);
    List<Recipe> findByCuisine(String cuisine);
    List<Recipe> findByDifficulty(Recipe.DifficultyLevel difficulty);
    
    @Query("{ 'tags': { $in: ?0 } }")
    List<Recipe> findByTagsIn(List<String> tags);
    
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<Recipe> searchByName(String keyword);
}
