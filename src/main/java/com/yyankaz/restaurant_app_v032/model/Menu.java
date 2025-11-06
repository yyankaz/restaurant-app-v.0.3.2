package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Set;

@Entity
public class Menu {
    @Id
    @GeneratedValue
    private Long id;
    @OneToMany
    private Set<DishCategory> dishCategories;
    @OneToMany
    private Set<DrinkCategory> drinkCategories;
}
