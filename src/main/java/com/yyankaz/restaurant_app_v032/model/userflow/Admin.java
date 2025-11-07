package com.yyankaz.restaurant_app_v032.model.userflow;

import com.yyankaz.restaurant_app_v032.model.Dish;
import com.yyankaz.restaurant_app_v032.model.Drink;
import com.yyankaz.restaurant_app_v032.model.Ingredient;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Admin extends User{
    @OneToMany
    private List<Dish> createdDishes;
    @OneToMany
    private List<Drink> createdDrinks;
    @OneToMany
    private List<Ingredient> createdIngredients;
}
