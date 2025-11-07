package com.yyankaz.restaurant_app_v032.mapper;

import com.yyankaz.restaurant_app_v032.dto.AdminDto;
import com.yyankaz.restaurant_app_v032.model.Dish;
import com.yyankaz.restaurant_app_v032.model.Drink;
import com.yyankaz.restaurant_app_v032.model.Ingredient;
import com.yyankaz.restaurant_app_v032.model.userflow.Admin;
import org.springframework.stereotype.Component;

@Component
public class AdminMapper {
    public AdminDto toDto(Admin admin){
        if(admin == null){
            return null;
        }

        AdminDto dto = new AdminDto();
        dto.setCreatedDishesId(admin.getCreatedDishes().stream().map(Dish::getId).toList());
        dto.setCreatedDrinksId(admin.getCreatedDrinks().stream().map(Drink::getId).toList());
        dto.setCreatedIngredientsId(admin.getCreatedIngredients().stream().map(Ingredient::getId).toList());
        return dto;
    }

    public Admin toEntity(AdminDto dto){
        if(dto == null){
            return null;
        }

        Admin admin = new Admin();
        //admin.setCreatedDishes();
        //admin.setCreatedDrinks();
        //admin.setCreatedIngredients();
        return admin;
    }
}
