package com.yyankaz.restaurant_app_v032.model;

import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.List;
import java.util.Set;

@Entity
public class Drink {
    @Id
    private Long id;
    private String drinkName;
    private Double drinkPrice;
    private String drinkDescription;
    private String drinkImageURL;
    private Admin createdBy;
    private DrinkCategory drinkCategory;
    private Set<Ingredient> drinkIngredients;
    private List<OrderedDrink> orderedDrinks;
}
