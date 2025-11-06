package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Set;

@Entity
public class DishCategory {
    @Id
    private Long id;
    private DishCategoryName dishCategoryName;
    private Menu menu;
    private Set<Dish> dishes;
}
