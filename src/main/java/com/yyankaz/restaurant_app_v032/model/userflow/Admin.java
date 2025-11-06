package com.yyankaz.restaurant_app_v032.model.userflow;

import com.yyankaz.restaurant_app_v032.model.Dish;
import com.yyankaz.restaurant_app_v032.model.Drink;
import com.yyankaz.restaurant_app_v032.model.Ingredient;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Admin extends User{
    @Id
    private Long id;
    private List<Dish> createdDishes;
    private List<Drink> createdDrinks;
    private List<Ingredient> createdIngredients;
}
