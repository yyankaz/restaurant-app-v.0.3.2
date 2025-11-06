package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Set;

@Entity
public class DrinkCategory {
    @Id
    private Long id;
    private DrinkCategoryName drinkCategoryName;
    private Menu menu;
    private Set<Drink> drinks;
}
