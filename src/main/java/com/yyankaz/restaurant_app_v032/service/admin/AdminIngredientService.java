package com.yyankaz.restaurant_app_v032.service.admin;

import com.yyankaz.restaurant_app_v032.model.Ingredient;

import java.util.List;

public interface AdminIngredientService {
    List<Ingredient> findAllIngredients();
    Ingredient createIngredient(Ingredient ingredient);
    Ingredient updateIngredient(Long id, Ingredient ingredient);
    void deleteIngredient(Long id);
}
