package com.yyankaz.restaurant_app_v032.service.admin;

import com.yyankaz.restaurant_app_v032.model.Drink;

import java.util.List;

public interface AdminDrinkService {
    List<Drink> findAllDrinks();
    List<Drink> findAllDrinksInCategory(Long categoryId);
    Drink createDrink(Drink drink);
    Drink updateDrink(Long id, Drink drink);
    void deleteDrink(Long id);
}
