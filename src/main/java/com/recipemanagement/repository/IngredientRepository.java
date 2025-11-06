package com.recipemanagement.repository;

import com.recipemanagement.model.Ingredient;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IngredientRepository extends MongoRepository<Ingredient, String> {
    List<Ingredient> findByUserId(String userId);
    List<Ingredient> findByUserIdAndCategory(String userId, String category);
    List<Ingredient> findByUserIdAndExpiryDateBefore(String userId, LocalDate date);
    void deleteByUserIdAndId(String userId, String id);
}
