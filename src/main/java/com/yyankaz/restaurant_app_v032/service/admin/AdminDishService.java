package com.yyankaz.restaurant_app_v032.service.admin;

import com.yyankaz.restaurant_app_v032.model.Dish;
import com.yyankaz.restaurant_app_v032.model.DishCategory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AdminDishService {
    List<Dish> findAllDishes();
    List<Dish> findAllDishesInCategory(Long categoryId);
    Dish createDish(Dish dish);
    Dish updateDish(Long id, Dish dish);
    void deleteDish(Long id);
}
