package com.yyankaz.restaurant_app_v032.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Menu {
    @Id
    @GeneratedValue
    private Long id;
    @OneToMany
    private Set<DishCategory> dishCategories;
    @OneToMany
    private Set<DrinkCategory> drinkCategories;
}
