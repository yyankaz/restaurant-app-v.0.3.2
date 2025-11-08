package com.yyankaz.restaurant_app_v032.service.admin.customer;

import com.yyankaz.restaurant_app_v032.model.Dish;

import java.util.List;

public interface CustomerDishService {
    List<Dish> findAllDishes();
    List<Dish> findDishesInCategory(Long id);
    Dish findDishById(Long id);
}
