package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Set;

@Entity
public class Menu {
    @Id
    private Long id;
    private Set<DishCategory> dishCategories;
    private Set<DrinkCategory> drinkCategories;
}
